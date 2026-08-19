package me.darbz.playground.client.event;

import me.darbz.playground.item.custom.RubySword;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;

public class RubySwordClientExtensions implements IClientItemExtensions {

    @Override
    public HumanoidModel.ArmPose getArmPose(
            LivingEntity entity,
            InteractionHand hand,
            ItemStack itemStack
    ) {
        if (itemStack.getItem() instanceof RubySword && entity.isUsingItem()) {
            return HumanoidModel.ArmPose.THROW_TRIDENT;
        }

        return null;
    }
}