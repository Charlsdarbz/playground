package me.darbz.playground.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class SnubNosedRevolverAmmo extends Item {
    public SnubNosedRevolverAmmo(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        player.displayClientMessage(Component.literal("Pew pew"), true);
        return InteractionResult.SUCCESS;
    }
}
