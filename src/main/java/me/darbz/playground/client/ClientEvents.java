package me.darbz.playground.client;

import com.zigythebird.playeranim.animation.PlayerAnimationController;
import com.zigythebird.playeranim.api.PlayerAnimationAccess;
import com.zigythebird.playeranim.api.PlayerAnimationFactory;
import com.zigythebird.playeranimcore.animation.layered.modifier.AbstractFadeModifier;
import com.zigythebird.playeranimcore.easing.EasingType;
import com.zigythebird.playeranimcore.api.firstPerson.FirstPersonConfiguration;
import com.zigythebird.playeranimcore.api.firstPerson.FirstPersonMode;
import com.zigythebird.playeranimcore.enums.PlayState;
import me.darbz.playground.Config;
import me.darbz.playground.Playground;
import me.darbz.playground.PlaygroundClient;
import me.darbz.playground.client.entity.GrenadeEntityRenderer;
import me.darbz.playground.client.entity.TestEntityRenderer;
import me.darbz.playground.client.entity.ThrownRubyAxeRenderer;
import me.darbz.playground.client.entity.ThrownRubySwordRenderer;
import me.darbz.playground.client.particle.FlashParticle;
import me.darbz.playground.entity.ModEntities;
import me.darbz.playground.particle.ModParticles;
import me.darbz.playground.tests.ManaHUD;
import me.darbz.playground.tests.ObjectiveHUD;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;

@EventBusSubscriber(modid = Playground.MODID, value = Dist.CLIENT)
public class ClientEvents {

    public static final Identifier LAYER = Identifier.fromNamespaceAndPath(Playground.MODID, "weapon_poses");

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        Playground.LOGGER.info("HELLO FROM CLIENT SETUP");
        Playground.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
        event.enqueueWork(() -> {
            PlayerAnimationFactory.ANIMATION_DATA_FACTORY.registerFactory(
                    LAYER,
                    1500,
                    player -> {
                        PlayerAnimationController controller = new PlayerAnimationController(
                                player,
                                (animationController, state, animSetter) -> PlayState.CONTINUE
                        );

                        controller.setFirstPersonMode(FirstPersonMode.THIRD_PERSON_MODEL);

                        controller.setFirstPersonConfiguration(
                                new FirstPersonConfiguration(true, true, true, true, false)
                        );
                        return controller;
                    }
            );

        });

    }

    @SubscribeEvent
    public static void onRegisterParticleProviders(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(ModParticles.GUNSHOT.get(), FlashParticle.GunshotFactory::new);
        event.registerSpriteSet(ModParticles.EXPLOSION.get(), FlashParticle.ExplosionFactory::new);
        event.registerSpriteSet(ModParticles.BIG_EXPLOSION.get(), FlashParticle.BigExplosionFactory::new);
    }

    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.TEST_ENTITY.get(), TestEntityRenderer::new);
        event.registerEntityRenderer(ModEntities.GRENADE_ENTITY.get(), GrenadeEntityRenderer::new);
        event.registerEntityRenderer(ModEntities.THROWN_RUBY_SWORD.get(), ThrownRubySwordRenderer::new);
        event.registerEntityRenderer(ModEntities.THROWN_RUBY_AXE.get(), ThrownRubyAxeRenderer::new);
    }

    @SubscribeEvent
    public static void onRenderGui(RenderGuiEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        int mouseX = (int) mc.mouseHandler.getScaledXPos(mc.getWindow());
        int mouseY = (int) mc.mouseHandler.getScaledYPos(mc.getWindow());
        render(event.getGuiGraphics(), mouseX, mouseY);
        ObjectiveHUD.render(event.getGuiGraphics(), mouseX, mouseY);
        ManaHUD.render(event.getGuiGraphics());
    }



    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        PlaygroundClient.tickCounter++;
        handleDance();
    }

    public static final Identifier DANCE = Identifier.fromNamespaceAndPath(Playground.MODID, "default_dance");

    /** Squared horizontal speed above which the emote is cancelled. */
    private static final double DANCE_CANCEL_SPEED = 0.003;

    private static boolean dancing = false;

    private static void handleDance() {
        Minecraft mc = Minecraft.getInstance();

        if (mc.player == null) {
            dancing = false;
            return;
        }

        boolean toggled = false;
        while (ModKeyMappings.DANCE.consumeClick()) {
            toggled = true;
        }

        // Like any self-respecting emote, walking off cancels it.
        boolean moving = mc.player.getDeltaMovement().horizontalDistanceSqr() > DANCE_CANCEL_SPEED;

        if (!toggled && !(dancing && moving)) {
            return;
        }

        PlayerAnimationController controller = (PlayerAnimationController) PlayerAnimationAccess
                .getPlayerAnimationLayer(mc.player, LAYER);

        if (controller == null) {
            return;
        }

        if (dancing) {
            controller.replaceAnimationWithFade(
                    AbstractFadeModifier.standardFadeOut(6, EasingType.EASE_IN_OUT_SINE), (Identifier) null);
            dancing = false;
        } else if (!moving) {
            controller.replaceAnimationWithFade(
                    AbstractFadeModifier.standardFadeIn(6, EasingType.EASE_IN_OUT_SINE), DANCE);
            dancing = true;
        }
    }

    public static void render(GuiGraphics graphics, int mouseX, int mouseY) {
        graphics.blit(
                RenderPipelines.GUI_TEXTURED,
                Identifier.withDefaultNamespace("textures/block/diamond_block.png"),
                (int) Config.X.get(), (int) Config.Y.get(),
                0, 0,
                Config.WIDTH.get(), Config.HEIGHT.get(),
                Config.WIDTH.get(), Config.HEIGHT.get()
        );
    }
}
