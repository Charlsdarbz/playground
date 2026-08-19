package me.darbz.playground.item.custom;

import com.zigythebird.playeranim.animation.PlayerAnimationController;
import com.zigythebird.playeranim.api.PlayerAnimationAccess;
import me.darbz.playground.Playground;
import me.darbz.playground.attachment.ModAttachments;
import me.darbz.playground.attachment.PlayerData;
import me.darbz.playground.client.ClientEvents;
import me.darbz.playground.entity.ThrownRubyAxe;
import me.darbz.playground.util.TextUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class RubyAxe extends Item {

    private static final int MANA_USAGE = 0;
    private static final int COOLDOWN = 200; // ticks

    public static final int RELEASE_TICK = 57;

    private static final float THROW_VELOCITY = 2.5F;
    private static final float THROW_INACCURACY = 1.0F;

    public RubyAxe(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (player.getCooldowns().isOnCooldown(player.getItemInHand(hand))) {
            return InteractionResult.FAIL;
        }

        int currentMana = player.getData(ModAttachments.PLAYER_MANA);

        if (currentMana < MANA_USAGE) {
            return InteractionResult.FAIL;
        }

        player.setData(ModAttachments.PLAYER_MANA, currentMana - MANA_USAGE);


        int remainingMana = (player.getData(ModAttachments.PLAYER_MANA) * 100) / PlayerData.MAX_MANA;

        player.displayClientMessage(
                Component.literal(
                        remainingMana + "%" +
                                TextUtils.toSmallCaps(" of your mana is remaining")
                ).withColor(0xFFFFF000),
                true
        );

        if (level.isClientSide()) {
            PlayerAnimationController controller = (PlayerAnimationController) PlayerAnimationAccess
                    .getPlayerAnimationLayer(player, ClientEvents.LAYER);

            if (controller != null) {
                Identifier animationID = Identifier.fromNamespaceAndPath(Playground.MODID, "ground_throw");
                controller.triggerAnimation(animationID);
            }
        } else {

            player.setData(ModAttachments.RUBY_AXE_THROW_DELAY, RELEASE_TICK);
            player.getCooldowns().addCooldown(player.getItemInHand(hand), COOLDOWN);
        }

        return InteractionResult.SUCCESS;
    }

    public static void releaseThrow(Player player) {
        if (!(player.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        InteractionHand hand;
        if (player.getMainHandItem().getItem() instanceof RubyAxe) {
            hand = InteractionHand.MAIN_HAND;
        } else if (player.getOffhandItem().getItem() instanceof RubyAxe) {
            hand = InteractionHand.OFF_HAND;
        } else {
            return;
        }

        ItemStack held = player.getItemInHand(hand);
        ItemStack thrown = held.copyWithCount(1);

        ThrownRubyAxe axe = Projectile.spawnProjectileFromRotation(
                ThrownRubyAxe::new, serverLevel, thrown, player, 0.0F, THROW_VELOCITY, THROW_INACCURACY
        );

        axe.setReturnSlot(hand == InteractionHand.MAIN_HAND ? player.getInventory().getSelectedSlot() : -1);

        if (player.hasInfiniteMaterials()) {
            axe.pickup = AbstractArrow.Pickup.CREATIVE_ONLY;
        } else {
            held.shrink(1);
        }

        serverLevel.playSound(null, axe, SoundEvents.TRIDENT_THROW.value(), SoundSource.PLAYERS, 1.0F, 0.9F);
    }
}
