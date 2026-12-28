package io.github.misterslime.astralysis.registry;

import io.github.misterslime.astralysis.Astralysis;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;

public class AstralysisAttributes {

	public static final Holder<Attribute> ASTRALYSIS = Registry.registerForHolder(
		BuiltInRegistries.ATTRIBUTE,
		Identifier.fromNamespaceAndPath(Astralysis.ID, "astralysis"),
		(new RangedAttribute("attribute.name.astralysis", (double)0, (double)0.0F, (double)1.0F)).setSyncable(true));
}
