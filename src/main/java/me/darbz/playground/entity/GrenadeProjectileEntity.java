package me.darbz.playground.entity;

import me.darbz.playground.item.ModItems;
import me.darbz.playground.util.BlockUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class GrenadeProjectileEntity extends AbstractArrow implements ItemSupplier {

    public GrenadeProjectileEntity(EntityType<? extends AbstractArrow> entityType, Level level) {
        super(entityType, level);
    }

    public GrenadeProjectileEntity(LivingEntity shooter, Level level) {
        super(ModEntities.GRENADE_ENTITY.get(), shooter, level, new ItemStack(ModItems.GRENADE_ITEM.get()), null);
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(ModItems.GRENADE_ITEM.get());
    }

    @Override
    public ItemStack getItem() {
        return this.getPickupItemStackOrigin();
    }

    public boolean isGrounded() { return isInGround(); }


    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        this.remove(RemovalReason.DISCARDED);
        for (BlockPos block : BlockUtils.getBlocksInRadius(serverLevel, new BlockPos(this.getBlockX(), this.getBlockY(), this.getBlockZ()), 4.0)) {
            BlockState state = serverLevel.getBlockState(block);
            FallingBlockEntity fallingBlockEntity = FallingBlockEntity.fall(
                    serverLevel,
                    block,
                    state

            );



            fallingBlockEntity.push(0.1, 0.5, 0.1);
            serverLevel.addFreshEntity(fallingBlockEntity);

        }
        serverLevel.explode(this, this.getX(), this.getY(), this.getZ(), 7f, Level.ExplosionInteraction.TNT);
    }

}
