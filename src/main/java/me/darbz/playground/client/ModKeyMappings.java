package me.darbz.playground.client;

import com.mojang.blaze3d.platform.InputConstants;
import me.darbz.playground.Playground;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = Playground.MODID, value = Dist.CLIENT)
public class ModKeyMappings {

    public static final KeyMapping.Category CATEGORY = new KeyMapping.Category(
            Identifier.fromNamespaceAndPath(Playground.MODID, "general")
    );

    /** Toggles the dance emote. Unbound keys in vanilla: G is free. */
    public static final KeyMapping DANCE = new KeyMapping(
            "key.playground.dance",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_G,
            CATEGORY
    );

    @SubscribeEvent
    public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        event.registerCategory(CATEGORY);
        event.register(DANCE);
    }
}
