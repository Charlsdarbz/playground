package me.darbz.playground.datagen;

import me.darbz.playground.Playground;
import me.darbz.playground.block.ModBlocks;
import me.darbz.playground.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;

import java.util.Optional;

public class ModModelProvider extends ModelProvider {

    private static final ModelTemplate FLAT_HANDHELD_GUN = new ModelTemplate(
            Optional.of(Identifier.fromNamespaceAndPath(Playground.MODID, "item/handheld_gun")),
            Optional.empty(),
            TextureSlot.LAYER0);

    public ModModelProvider(PackOutput output) {
        super(output, Playground.MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        blockModels.createTrivialCube(ModBlocks.EXAMPLE_BLOCK.get());

        itemModels.generateFlatItem(ModItems.EXAMPLE_ITEM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SNUB_NOSED_REVOLVER.get(), FLAT_HANDHELD_GUN);
        itemModels.generateFlatItem(ModItems.SNUB_NOSED_REVOLVER_AMMO.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.DEBUG_ITEM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.GRENADE_ITEM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RUBY_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ModItems.RUBY_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
    }
}
