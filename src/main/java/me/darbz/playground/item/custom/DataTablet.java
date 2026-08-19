package me.darbz.playground.item.custom;

import me.darbz.playground.data.ModDataComponents;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;

import java.util.function.Consumer;

public class DataTablet extends Item {
    public DataTablet(Properties properties) {
        super(properties);
    }
    @Override
    public InteractionResult use(@NonNull Level level, @NonNull Player player, @NonNull InteractionHand hand) {
        if (player.getItemInHand(hand).has(ModDataComponents.COORDINATES)) {
            player.getItemInHand(hand).remove(ModDataComponents.COORDINATES);
        }


        return InteractionResult.SUCCESS;
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return stack.has(ModDataComponents.COORDINATES); // make have enchant glint if has the data component
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltipAdder, TooltipFlag flag) {
        if (stack.has(ModDataComponents.COORDINATES)) {
            BlockPos position = stack.get(ModDataComponents.COORDINATES); // get the coordinates
            String foundPosition = "(" + position.getX() + ", " + position.getY() + ", " + position.getZ() + ")";
            tooltipAdder.accept(Component.literal(foundPosition));
        }
    }
}
