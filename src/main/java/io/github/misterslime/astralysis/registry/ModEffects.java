package io.github.misterslime.astralysis.registry;

import io.github.misterslime.astralysis.Astralysis;
import io.github.misterslime.astralysis.effect.AstralysisEffect;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class ModEffects {

	public static final Holder<MobEffect> ASTRALYSIS = registerMobEffect("astralysis",
		new AstralysisEffect(MobEffectCategory.NEUTRAL, 3402751, ParticleTypes.ITEM_SLIME)
			.addAttributeModifier(ModAttributes.ASTRALYSIS, Identifier.withDefaultNamespace("effect.astralysis.transform"), 1.0, AttributeModifier.Operation.ADD_VALUE)
			.addAttributeModifier(Attributes.ATTACK_DAMAGE, Identifier.withDefaultNamespace("effect.astralysis.strength"), 5.0, AttributeModifier.Operation.ADD_VALUE)
			.addAttributeModifier(Attributes.ARMOR, Identifier.withDefaultNamespace("effect.astralysis.armor"), 10.0, AttributeModifier.Operation.ADD_VALUE)
			.addAttributeModifier(Attributes.ARMOR_TOUGHNESS, Identifier.withDefaultNamespace("effect.astralysis.toughness"), 3.0, AttributeModifier.Operation.ADD_VALUE));

	private static Holder<MobEffect> registerMobEffect(String name, MobEffect effect) {
		return Registry.registerForHolder(
			BuiltInRegistries.MOB_EFFECT,
			Identifier.fromNamespaceAndPath(Astralysis.ID, name),
			effect);
	}

	public static void initialize() {
	}
}
