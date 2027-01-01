package io.github.misterslime.astralysis.registry;

import io.github.misterslime.astralysis.Astralysis;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;

public class ModEntityTypeIds {
	public static ResourceKey<EntityType<?>> ASTRAL_GOOP_BUNNY =
		ResourceKey.create(Registries.ENTITY_TYPE,  Identifier.fromNamespaceAndPath(Astralysis.ID, "astral_goop_bunny"));
	public static ResourceKey<EntityType<?>> CURE_DART =
		ResourceKey.create(Registries.ENTITY_TYPE,  Identifier.fromNamespaceAndPath(Astralysis.ID, "cure_dart"));
}
