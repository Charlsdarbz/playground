package me.darbz.playground.item;

import me.darbz.playground.Playground;
import me.darbz.playground.block.ModBlocks;
import me.darbz.playground.data.ModDataComponents;
import me.darbz.playground.item.custom.*;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Playground.MODID);
    public static final DeferredItem<BlockItem> EXAMPLE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("example_block", ModBlocks.EXAMPLE_BLOCK);

    // Creates a new food item with the id "playground:example_id", nutrition 1 and saturation 2
    public static final DeferredItem<Item> EXAMPLE_ITEM = ITEMS.registerSimpleItem("example_item", properties -> properties.food(new FoodProperties.Builder()
            .alwaysEdible().nutrition(1).saturationModifier(2f).build()));

    public static final DeferredItem<Item> SNUB_NOSED_REVOLVER =
            ITEMS.registerItem("snub_nosed_revolver",
                    SnubNosedRevolver::new, properties -> properties.stacksTo(1));

    public static final DeferredItem<Item> SNUB_NOSED_REVOLVER_AMMO =
            ITEMS.registerItem("snub_nosed_revolver_ammo",
                    SnubNosedRevolverAmmo::new, properties -> properties.stacksTo(16));

    public static final DeferredItem<Item> DEBUG_ITEM =
            ITEMS.registerItem("debug_item",
                    DebugItem::new, properties -> properties.stacksTo(1));

    public static final DeferredItem<Item> GRENADE_ITEM =
            ITEMS.registerItem("grenade_item",
                    Grenade::new, properties -> properties.stacksTo(16));

    public static final DeferredItem<Item> RUBY_SWORD =
            ITEMS.registerItem("ruby_sword",
                    RubySword::new, properties -> properties.stacksTo(1));

    public static final DeferredItem<Item> RUBY_AXE =
            ITEMS.registerItem("ruby_axe",
                    RubyAxe::new, properties -> properties.stacksTo(1));



}
