package me.darbz.playground.registries;

import me.darbz.playground.Playground;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import static me.darbz.playground.item.ModItems.*;

public class CreativeModeTabsRegistry {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Playground.MODID);

    // Creates a creative tab with the id "playground:example_tab" for the example item, that is placed after the combat tab
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> EXAMPLE_TAB = CREATIVE_MODE_TABS.register("example_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.playground")) //The language key for the title of your CreativeModeTab
            .withTabsBefore(net.minecraft.world.item.CreativeModeTabs.COMBAT)
            .icon(() -> EXAMPLE_ITEM.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                // add items to tab (// Add the example item to the tab. For your own tabs, this method is preferred over the event/)
                output.accept(EXAMPLE_ITEM.get());
                output.accept(SNUB_NOSED_REVOLVER.get());
                output.accept(SNUB_NOSED_REVOLVER_AMMO.get());
                output.accept(DEBUG_ITEM.get());
                output.accept(GRENADE_ITEM.get());
            }).build());
}
