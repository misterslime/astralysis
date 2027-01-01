package io.github.misterslime.astralysis.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class AstralysisDatagen implements DataGeneratorEntrypoint {

	@Override
	public void onInitializeDataGenerator(FabricDataGenerator generator) {

		FabricDataGenerator.Pack pack = generator.createPack();
		pack.addProvider(AstraModels::new);
	}



}
