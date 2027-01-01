package io.github.misterslime.astralysis.registry;

import io.github.misterslime.astralysis.entity.AstralGoopBunnyEntity;
import io.github.misterslime.astralysis.entity.CureDart;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;

public class ModEntityTypes {
	public static final EntityType<AstralGoopBunnyEntity> ASTRAL_GOOP_BUNNY = register(
		ModEntityTypeIds.ASTRAL_GOOP_BUNNY,
		EntityType.Builder.<AstralGoopBunnyEntity>of(AstralGoopBunnyEntity::new, MobCategory.MISC)
			.sized(0.75f, 1.75f),
		AstralGoopBunnyEntity.createMiniGolemAttributes()
	);

	//putting this off for now, idk what to do about line 27 in this folder

	/*
	public static final EntityType<CureDart> CURE_DART = register(
		ModEntityTypeIds.CURE_DART,
		EntityType.Builder.<CureDart>of(
			CureDart::new, //smth's up with this
			MobCategory.MISC)
				.noLootTable()
				.sized(0.5F, 0.5F)
				.eyeHeight(0.13F)
				.clientTrackingRange(4)
				.updateInterval(20),
		EntityType.Builder<T> builder //make this but for real
	);

	 */


	private static <T extends Entity> EntityType<T> register(ResourceKey<EntityType<?>> key, EntityType.Builder<T> builder) {
		return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
	}

	private static <T extends LivingEntity> EntityType<T> register(ResourceKey<EntityType<?>> key, EntityType.Builder<T> builder, AttributeSupplier.Builder attributes) {
		EntityType<T> type = register(key, builder);
		FabricDefaultAttributeRegistry.register(type, attributes);
		return type;
	}

	public static void initialize() {
	}
}
