package io.github.misterslime.astralysis.registry;

import io.github.misterslime.astralysis.Astralysis;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;

public class ModEntityTypeIds {
	public static ResourceKey<EntityType<?>> MINI_GOLEM =
		ResourceKey.create(Registries.ENTITY_TYPE,  Identifier.fromNamespaceAndPath(Astralysis.ID, "mini_golem"));
}
