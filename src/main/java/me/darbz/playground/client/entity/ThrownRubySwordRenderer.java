package me.darbz.playground.client.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import me.darbz.playground.PlaygroundClient;
import me.darbz.playground.client.entity.state.ThrownRubySwordRenderState;
import me.darbz.playground.entity.ThrownRubySword;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;

public class ThrownRubySwordRenderer extends EntityRenderer<ThrownRubySword, ThrownRubySwordRenderState> {
    private static final float SCALE = 2.25F;
    private static final float BLADE_ALIGNMENT = -135.0F;

    private final ItemModelResolver itemModelResolver;

    public ThrownRubySwordRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.itemModelResolver = context.getItemModelResolver();
    }

    @Override
    public void submit(ThrownRubySwordRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState cameraState) {
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(state.yRot - 90.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(state.xRot + 90.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(BLADE_ALIGNMENT));
        poseStack.scale(SCALE, SCALE, SCALE);
        state.item.submit(poseStack, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);
        poseStack.popPose();
        super.submit(state, poseStack, collector, cameraState);
    }

    @Override
    public ThrownRubySwordRenderState createRenderState() {
        return new ThrownRubySwordRenderState();
    }

    @Override
    public void extractRenderState(ThrownRubySword entity, ThrownRubySwordRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.yRot = entity.getYRot(partialTick);
        state.xRot = entity.getXRot(partialTick);
        this.itemModelResolver.updateForNonLiving(state.item, entity.getPickupItemStackOrigin(), ItemDisplayContext.NONE, entity);
    }
}
