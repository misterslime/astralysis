package io.github.misterslime.astralysis.registry;

import io.github.misterslime.astralysis.Astralysis;
import io.github.misterslime.astralysis.items.CureDartItem;
import io.github.misterslime.astralysis.items.LarvaeItem;
import io.github.misterslime.astralysis.items.MisterBeastBurgerItem;
import io.github.misterslime.astralysis.items.SelfCureItem;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Consumable;

import java.util.function.Function;

public class ModItems {

	//default larvae for the default goop texture
	public static LarvaeItem ASTRALYSIS_LARVAE = register("astralysis_larvae", p -> new LarvaeItem(0,p),
		new LarvaeItem.Properties().food(
			new FoodProperties.Builder()
				.nutrition(0)
				.saturationModifier(0.0f)
				.alwaysEdible().build(),
			Consumable.builder()
				.consumeSeconds(2.4F).build()
		));
	//we can make more larvae as needed, if we add more textures

	//non-larvae items
	public static SelfCureItem ASTRALYSIS_CURE = register("astralysis_cure", SelfCureItem::new,
		new SelfCureItem.Properties().food(
			new FoodProperties.Builder()
				.nutrition(0)
				.saturationModifier(0.0f)
				.alwaysEdible().build(),
			Consumable.builder()
				.consumeSeconds(2.4F).build()
		));
	public static CureDartItem CURE_DART = register("cure_dart", CureDartItem::new, new CureDartItem.Properties());
	public static MisterBeastBurgerItem MISTER_BEAST_BURGER = register("beast_charm", MisterBeastBurgerItem::new, new MisterBeastBurgerItem.Properties());


	public static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
		// Create the item key.
		ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Astralysis.ID, name));

		// Create the item instance.
		T item = itemFactory.apply(settings.setId(itemKey));

		// Register the item.
		Registry.register(BuiltInRegistries.ITEM, itemKey, item);

		return item;
	}

	public static final ResourceKey<CreativeModeTab> CUSTOM_CREATIVE_TAB_KEY = ResourceKey.create(
		BuiltInRegistries.CREATIVE_MODE_TAB.key(), Identifier.fromNamespaceAndPath(Astralysis.ID, "creative_tab")
	);
	public static final CreativeModeTab CUSTOM_CREATIVE_TAB = FabricCreativeModeTab.builder()
		.icon(() -> new ItemStack(ASTRALYSIS_LARVAE))
		.title(Component.translatable("creativeTab.astralysis"))
		.displayItems((params, output) -> {
			output.accept(ASTRALYSIS_LARVAE);

			output.accept(ASTRALYSIS_CURE);
			output.accept(CURE_DART);
			output.accept(MISTER_BEAST_BURGER);
		})
		.build();

	public static void initialize() {
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CUSTOM_CREATIVE_TAB_KEY, CUSTOM_CREATIVE_TAB);
	}
}
