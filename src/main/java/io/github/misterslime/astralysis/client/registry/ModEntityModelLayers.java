package io.github.misterslime.astralysis.client.registry;

import io.github.misterslime.astralysis.Astralysis;
import io.github.misterslime.astralysis.client.entity.AstralGoopBunnyEntityModel;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;

public class ModEntityModelLayers {
	public static final ModelLayerLocation ASTRAL_GOOP_BUNNY = createMain("astral_goop_bunny");

	private static ModelLayerLocation createMain(String name) {
		return new ModelLayerLocation(Identifier.fromNamespaceAndPath(Astralysis.ID, "astral_goop_bunny"), "main");
	}

	public static void registerModelLayers() {
		ModelLayerRegistry.registerModelLayer(ModEntityModelLayers.ASTRAL_GOOP_BUNNY, AstralGoopBunnyEntityModel::getTexturedModelData);
	}
}
