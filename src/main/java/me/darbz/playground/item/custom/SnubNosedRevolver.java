package me.darbz.playground.item.custom;

import me.darbz.playground.particle.ModParticles;
import net.minecraft.client.particle.Particle;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class SnubNosedRevolver extends Item {
    public SnubNosedRevolver(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (hand != InteractionHand.MAIN_HAND) return InteractionResult.FAIL;
        if (!level.isClientSide()) return InteractionResult.FAIL;
        player.playSound(SoundEvents.FIREWORK_ROCKET_BLAST, 1.0F, -1.0F);
        level.addParticle(ModParticles.GUNSHOT.value(), player.getX(), player.getY(), player.getZ(), 0.0, 0.0, 0.0);

        return InteractionResult.PASS;
    }
}
