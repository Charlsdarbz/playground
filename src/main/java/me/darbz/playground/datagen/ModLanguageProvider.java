package me.darbz.playground.datagen;

import me.darbz.playground.Playground;
import me.darbz.playground.block.ModBlocks;
import me.darbz.playground.item.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModLanguageProvider extends LanguageProvider {

    public ModLanguageProvider(PackOutput output) {
        super(output, Playground.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add("itemGroup.playground", "Example Mod Tab");

        addBlock(ModBlocks.EXAMPLE_BLOCK, "Example Block");

        addItem(ModItems.EXAMPLE_ITEM, "Example Item");
        addItem(ModItems.SNUB_NOSED_REVOLVER, "Snub Nosed Revolver");
        addItem(ModItems.SNUB_NOSED_REVOLVER_AMMO, "Snub Nosed Revolver Ammo");

        add("key.category.playground.general", "Playground");
        add("key.playground.dance", "Dance");

        add("playground.configuration.title", "Playground Configs");
        add("playground.configuration.section.playground.common.toml", "Playground Configs");
        add("playground.configuration.section.playground.common.toml.title", "Playground Configs");
        add("playground.configuration.items", "Item List");
        add("playground.configuration.logDirtBlock", "Log Dirt Block");
        add("playground.configuration.magicNumberIntroduction", "Magic Number Text");
        add("playground.configuration.magicNumber", "Magic Number");
    }
}
