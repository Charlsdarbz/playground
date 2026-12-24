package me.darbz.playground;

import me.darbz.playground.attachment.ModAttachments;
import me.darbz.playground.attachment.PlayerData;
import me.darbz.playground.block.ModBlocks;
import me.darbz.playground.data.ModDataComponents;
import me.darbz.playground.entity.ModEntities;
import me.darbz.playground.item.ModItems;
import me.darbz.playground.particle.ModParticles;
import me.darbz.playground.registries.CreativeModeTabsRegistry;
import me.darbz.playground.util.HUDUtils;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(Playground.MODID)
public class Playground {
    public static final String MODID = "playground";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final HUDUtils hudUtils = new HUDUtils();
    public static final PlayerData playerData = new PlayerData();


    public static final boolean DISPLAY_OBJECTIVE_HUD = false;
    public static final boolean DISPLAY_ANY_HUD_THAT_ARENT_MM_HUD = true;

    public static int zombieKills = 0;
    public static int stoneMined = 0;

    public static int tickCounter = 0;
    
    
    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public Playground(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
        // register all the weird stuff that the Mod Template gave
        registerAll(modEventBus, modContainer);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("Hello from -> {}", MODID);
    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(ModItems.EXAMPLE_BLOCK_ITEM);
        }
    }

    private void registerAll(IEventBus modEventBus, ModContainer modContainer) {
        // Register the Deferred Register to the mod event bus so blocks get registered
        ModBlocks.BLOCKS.register(modEventBus);
        // Register the Deferred Register to the mod event bus so items get registered
        ModItems.ITEMS.register(modEventBus);
        // Register the Deferred Register to the mod event bus so tabs get registered
        CreativeModeTabsRegistry.CREATIVE_MODE_TABS.register(modEventBus);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.CLIENT, Config.SPEC);

        // register data components
        ModDataComponents.register(modEventBus);

        // register particle types
        ModParticles.register(modEventBus);

        // register entities
        ModEntities.init();
        ModEntities.ENTITY_TYPES.register(modEventBus);

        // register attachments
        ModAttachments.ATTACHMENTS.register(modEventBus);
    }
}
