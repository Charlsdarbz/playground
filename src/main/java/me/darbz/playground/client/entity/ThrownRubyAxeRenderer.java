package me.darbz.playground.client.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import me.darbz.playground.client.entity.state.ThrownRubyAxeRenderState;
import me.darbz.playground.entity.ThrownRubyAxe;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;

public class ThrownRubyAxeRenderer extends EntityRenderer<ThrownRubyAxe, ThrownRubyAxeRenderState> {
    private static final float SCALE = 2.0F;
    private static final float HEAD_ALIGNMENT = -135.0F;

    private final ItemModelResolver itemModelResolver;

    public ThrownRubyAxeRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.itemModelResolver = context.getItemModelResolver();
    }

    @Override
    public void submit(ThrownRubyAxeRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState cameraState) {
        poseStack.pushPose();
        // Align to the flight path, then tumble end-over-end within that plane.
        poseStack.mulPose(Axis.YP.rotationDegrees(state.yRot - 90.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(state.xRot + 90.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(state.spin));
        poseStack.mulPose(Axis.ZP.rotationDegrees(HEAD_ALIGNMENT));
        poseStack.scale(SCALE, SCALE, SCALE);
        state.item.submit(poseStack, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);
        poseStack.popPose();
        super.submit(state, poseStack, collector, cameraState);
    }

    @Override
    public ThrownRubyAxeRenderState createRenderState() {
        return new ThrownRubyAxeRenderState();
    }

    @Override
    public void extractRenderState(ThrownRubyAxe entity, ThrownRubyAxeRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.yRot = entity.getYRot(partialTick);
        state.xRot = entity.getXRot(partialTick);
        state.spin = entity.getSpin(partialTick);
        this.itemModelResolver.updateForNonLiving(state.item, entity.getPickupItemStackOrigin(), ItemDisplayContext.NONE, entity);
    }
}
