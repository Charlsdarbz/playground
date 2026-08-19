package me.darbz.playground.entity;

import me.darbz.playground.item.ModItems;

import java.util.Collection;
import java.util.List;

import me.darbz.playground.util.BlockUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileDeflection;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

/**
 * The axe thrown by {@link me.darbz.playground.item.custom.RubyAxe}. It boomerangs:
 * once it hits something - or after {@link #RETURN_AFTER_TICKS} of flight if it hits
 * nothing - it turns around, homes in on its owner and drops back into the slot it was
 * thrown from. Unlike {@link ThrownRubySword} the return is unconditional rather than
 * driven by a Loyalty enchantment.
 */
public class ThrownRubyAxe extends AbstractArrow {

    private static final float DAMAGE = 9.0F;

    /** Degrees of end-over-end tumble per tick while airborne. */
    private static final float SPIN_PER_TICK = 50.0F;

    /** Ticks of outbound flight before the axe turns around on its own. */
    private static final int RETURN_AFTER_TICKS = 20;

    /** Homing acceleration on the way back - equivalent to a Loyalty III trident. */
    private static final int RETURN_STRENGTH = 3;

    private boolean dealtDamage = false;
    private boolean returning = false;

    /** Accumulated tumble angle, held still while the axe is stuck in a block. */
    private float spin;

    /** Hotbar slot to drop back into on arrival; -1 means any free slot. */
    private int returnSlot = -1;

    public ThrownRubyAxe(EntityType<? extends ThrownRubyAxe> type, Level level) {
        super(type, level);
    }

    public ThrownRubyAxe(Level level, LivingEntity shooter, ItemStack pickupItemStack) {
        super(ModEntities.THROWN_RUBY_AXE.get(), shooter, level, pickupItemStack, null);
    }

    public ThrownRubyAxe(Level level, double x, double y, double z, ItemStack pickupItemStack) {
        super(ModEntities.THROWN_RUBY_AXE.get(), x, y, z, level, pickupItemStack, pickupItemStack);
    }

    public void setReturnSlot(int returnSlot) {
        this.returnSlot = returnSlot;
    }

    @Override
    public void tick() {
        if (this.inGroundTime > 4) {
            this.dealtDamage = true;
        }

        if (this.inGroundTime == 0) {
            this.spin += SPIN_PER_TICK;
        }

        Entity owner = this.getOwner();
        boolean shouldReturn = this.dealtDamage || this.isNoPhysics() || this.tickCount >= RETURN_AFTER_TICKS;

        if (owner != null && shouldReturn) {
            if (!this.isAcceptibleReturnOwner()) {
                // Owner logged out or died - leave the axe on the floor rather than
                // homing at a player who is not there any more.
                if (this.level() instanceof ServerLevel serverLevel && this.pickup == Pickup.ALLOWED) {
                    this.spawnAtLocation(serverLevel, this.getPickupItem(), 0.1F);
                }
                this.discard();
            } else {
                if (!this.returning) {
                    this.returning = true;
                    if (!this.level().isClientSide()) {
                        this.playSound(SoundEvents.TRIDENT_RETURN, 8.0F, 1.2F);
                    }
                }

                this.setNoPhysics(true);
                Vec3 toOwner = owner.getEyePosition().subtract(this.position());
                this.setPosRaw(this.getX(), this.getY() + toOwner.y * 0.015 * RETURN_STRENGTH, this.getZ());
                this.setDeltaMovement(
                        this.getDeltaMovement().scale(0.95).add(toOwner.normalize().scale(0.05 * RETURN_STRENGTH))
                );
            }
        }

        super.tick();
    }

    private boolean isAcceptibleReturnOwner() {
        Entity owner = this.getOwner();
        if (owner == null || !owner.isAlive()) {
            return false;
        }
        return !(owner instanceof ServerPlayer) || !owner.isSpectator();
    }

    public float getSpin(float partialTick) {
        return this.inGroundTime > 0 ? this.spin : this.spin + SPIN_PER_TICK * partialTick;
    }

    @Override
    protected @Nullable EntityHitResult findHitEntity(Vec3 startVec, Vec3 endVec) {
        return this.dealtDamage ? null : super.findHitEntity(startVec, endVec);
    }

    @Override
    protected Collection<EntityHitResult> findHitEntities(Vec3 startVec, Vec3 endVec) {
        EntityHitResult hit = this.findHitEntity(startVec, endVec);
        return hit != null ? List.of(hit) : List.of();
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        Entity entity = result.getEntity();
        Entity owner = this.getOwner();
        DamageSource damageSource = this.damageSources().thrown(this, owner == null ? this : owner);

        float damage = DAMAGE;
        if (this.level() instanceof ServerLevel serverLevel) {
            damage = EnchantmentHelper.modifyDamage(serverLevel, this.getWeaponItem(), entity, damageSource, damage);
        }

        this.dealtDamage = true;
        if (entity.hurtOrSimulate(damageSource, damage)) {
            if (entity.getType() == EntityType.ENDERMAN) {
                return;
            }

            if (this.level() instanceof ServerLevel serverLevel) {
                EnchantmentHelper.doPostAttackEffectsWithItemSourceOnBreak(
                        serverLevel, entity, damageSource, this.getWeaponItem(), item -> this.kill(serverLevel)
                );
            }

            if (entity instanceof LivingEntity living) {
                this.doKnockback(living, damageSource);
                this.doPostHurtEffects(living);
            }
        }

        this.deflect(ProjectileDeflection.REVERSE, entity, this.owner, false);
        this.setDeltaMovement(this.getDeltaMovement().multiply(0.02, 0.2, 0.02));
        this.playSound(SoundEvents.TRIDENT_HIT, 1.0F, 1.0F);

    }

    /**
     * Catching the axe puts it back in the slot it was thrown from when that slot is
     * still free, so it lands in your hand rather than the first gap in your pack.
     */
    @Override
    protected boolean tryPickup(Player player) {
        if (this.isNoPhysics() && this.ownedBy(player)) {
            if (this.pickup == Pickup.CREATIVE_ONLY) {
                return player.hasInfiniteMaterials();
            }
            if (this.pickup == Pickup.ALLOWED) {
                if (this.returnSlot >= 0 && player.getInventory().getItem(this.returnSlot).isEmpty()) {
                    player.getInventory().setItem(this.returnSlot, this.getPickupItem());
                    return true;
                }
                return player.getInventory().add(this.getPickupItem());
            }
        }
        return super.tryPickup(player);
    }

    @Override
    public void playerTouch(Player player) {
        if (this.ownedBy(player) || this.getOwner() == null) {
            super.playerTouch(player);
        }
    }

    /**
     * A returning axe should not time out mid-flight. Anything else - including an axe
     * lying around because its owner went offline - despawns normally, so a lost owner
     * can't leave the entity in the world forever.
     */
    @Override
    public void tickDespawn() {
        if (!this.returning || this.pickup != Pickup.ALLOWED) {
            super.tickDespawn();
        }
    }

    @Override
    public ItemStack getWeaponItem() {
        return this.getPickupItemStackOrigin();
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(ModItems.RUBY_AXE.get());
    }

    @Override
    protected SoundEvent getDefaultHitGroundSoundEvent() {
        return SoundEvents.TRIDENT_HIT_GROUND;
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.dealtDamage = input.getBooleanOr("DealtDamage", false);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putBoolean("DealtDamage", this.dealtDamage);
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        this.remove(RemovalReason.DISCARDED);
        for (BlockPos block : BlockUtils.getBlocksInRadius(serverLevel, new BlockPos(this.getBlockX(), this.getBlockY(), this.getBlockZ()), 8.0)) {
            BlockState state = serverLevel.getBlockState(block);
            FallingBlockEntity fallingBlockEntity = FallingBlockEntity.fall(
                    serverLevel,
                    block,
                    state

            );


            if (Math.random() < 0.05) {
                fallingBlockEntity.push(0.1, 4.5, 0.1);
                serverLevel.addFreshEntity(fallingBlockEntity);
            }

        }
        serverLevel.explode(this, this.getX(), this.getY(), this.getZ(), 3f, Level.ExplosionInteraction.TNT);
    }

}
