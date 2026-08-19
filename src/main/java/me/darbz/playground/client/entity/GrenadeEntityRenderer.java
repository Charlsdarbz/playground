package me.darbz.playground.client.entity;

import me.darbz.playground.entity.GrenadeProjectileEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;

public class GrenadeEntityRenderer extends ThrownItemRenderer<GrenadeProjectileEntity> {
    public GrenadeEntityRenderer(EntityRendererProvider.Context context) {
        super(context, 1.0F, false);
    }
}
