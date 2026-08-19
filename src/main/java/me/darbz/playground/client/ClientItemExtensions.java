package me.darbz.playground.client;

import me.darbz.playground.Playground;
import me.darbz.playground.client.event.RubySwordClientExtensions;
import me.darbz.playground.item.ModItems;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@EventBusSubscriber(
        modid = Playground.MODID,
        value = Dist.CLIENT
)
public class ClientItemExtensions {

    @SubscribeEvent
    public static void register(RegisterClientExtensionsEvent event) {
        event.registerItem(
                new RubySwordClientExtensions(),
                ModItems.RUBY_SWORD.get()
        );
    }
}