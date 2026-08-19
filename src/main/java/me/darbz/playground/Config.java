package me.darbz.playground;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Neo's config APIs
@EventBusSubscriber(modid = Playground.MODID)
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    static final ModConfigSpec.BooleanValue LOG_DIRT_BLOCK = BUILDER.comment("Whether to log the dirt block on common setup").define("logDirtBlock", true);

    public static final ModConfigSpec.IntValue MAGIC_NUMBER = BUILDER.comment("A magic number").defineInRange("magicNumber", 42, 0, Integer.MAX_VALUE);

    public static final ModConfigSpec.ConfigValue<String> MAGIC_NUMBER_INTRODUCTION = BUILDER.comment("What you want the introduction message to be for the magic number").define("magicNumberIntroduction", "The magic number is... ");

    // a list of strings that are treated as resource locations for items
    public static final ModConfigSpec.ConfigValue<List<? extends String>> ITEM_STRINGS = BUILDER.comment("A list of items to log on common setup.").defineListAllowEmpty("items", List.of("minecraft:iron_ingot"), Config::validateItemName);

    // a list of objectives just gonna do random ones for now
    public static final ModConfigSpec.ConfigValue<List<? extends String>> OBJECTIVES = BUILDER.comment("A list of objectives.").defineListAllowEmpty("objectives",
            List.of("kill_10_zombies", "mine_64_stone"),
            () -> "",
            obj -> obj instanceof String);

    public static final ModConfigSpec.IntValue WIDTH = BUILDER.defineInRange("width", 24, 0, Integer.MAX_VALUE);
    public static final ModConfigSpec.IntValue HEIGHT = BUILDER.defineInRange("height", 24, 0, Integer.MAX_VALUE);
    public static final ModConfigSpec.IntValue X = BUILDER.defineInRange("x", 200, 0, Integer.MAX_VALUE);
    public static final ModConfigSpec.IntValue Y = BUILDER.defineInRange("y", 200, 0, Integer.MAX_VALUE);


    static final ModConfigSpec SPEC = BUILDER.build();

    public static boolean logDirtBlock;
    public static int magicNumber;
    public static String magicNumberIntroduction;
    public static Set<Item> items;
    public static int width;
    public static int height;
    public static double x;
    public static double y;
    public static List<? extends String> objectives;


    private static boolean validateItemName(final Object obj) {
        return obj instanceof String itemName && BuiltInRegistries.ITEM.containsKey(Objects.requireNonNull(Identifier.tryParse(itemName)));
    }

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        logDirtBlock = LOG_DIRT_BLOCK.get();
        magicNumber = MAGIC_NUMBER.get();
        magicNumberIntroduction = MAGIC_NUMBER_INTRODUCTION.get();
        width = WIDTH.get();
        height = HEIGHT.get();
        x = X.get();
        y = Y.get();
        objectives = OBJECTIVES.get();


        // convert the list of strings into a set of items
        items = ITEM_STRINGS.get().stream().map(itemName -> BuiltInRegistries.ITEM.getValue(Objects.requireNonNull(Identifier.tryParse(itemName)))).collect(Collectors.toSet());
    }
}
