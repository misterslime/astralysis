package io.github.misterslime.astralysis.datagen;

import io.github.misterslime.astralysis.registry.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;

public class AstraModels extends FabricModelProvider {
	public AstraModels(FabricPackOutput output) {
		super(output);
	}

	@Override
	public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {

	}

	@Override
	public void generateItemModels(ItemModelGenerators itemModelGenerator) {
		itemModelGenerator.generateFlatItem(ModItems.ASTRALYSIS_LARVAE.asItem(), ModelTemplates.FLAT_ITEM);

		itemModelGenerator.generateFlatItem(ModItems.ASTRALYSIS_CURE.asItem(), ModelTemplates.FLAT_ITEM);
		itemModelGenerator.generateFlatItem(ModItems.CURE_DART.asItem(), ModelTemplates.FLAT_ITEM);
		itemModelGenerator.generateFlatItem(ModItems.MISTER_BEAST_BURGER.asItem(), ModelTemplates.FLAT_ITEM);
	}
}
