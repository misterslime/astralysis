package io.github.misterslime.astralysis.client;

import io.github.misterslime.astralysis.Astralysis;
import io.github.misterslime.astralysis.client.entity.AstralGoopBunnyEntityRenderer;
import io.github.misterslime.astralysis.client.registry.ModEntityModelLayers;
import io.github.misterslime.astralysis.registry.ModAttributes;
import io.github.misterslime.astralysis.registry.ModEntityTypes;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.CommonColors;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;

public class AstralysisClient implements ClientModInitializer {

	public static final Identifier HUNGER_WARNING_HUD_ID = Identifier.fromNamespaceAndPath(Astralysis.ID, "hunger_warning_hud_element");

	@Override
	public void onInitializeClient() {

		HudElementRegistry.attachElementBefore(VanillaHudElements.TITLE_AND_SUBTITLE, HUNGER_WARNING_HUD_ID, (graphics) -> {
			Player player = Minecraft.getInstance().player;
			if (player == null
				|| player.getAttributeValue(ModAttributes.ASTRALYSIS) == 0.0F
				|| !Minecraft.getInstance().options.getCameraType().isFirstPerson()

			) return;

			int foodLevel = player.getFoodData().getFoodLevel();
			if (foodLevel > 6) return;

			graphics.pose().pushMatrix();
			graphics.pose().translate(graphics.guiWidth() / 2f, graphics.guiHeight() - 56f);

			float scale = 1f + Mth.sin((Minecraft.getInstance().player.tickCount) * 0.5) * 0.02f;
			graphics.pose().scale(scale, scale);

			int color = ARGB.color(1f, CommonColors.WHITE);

			Component text = Component.translatable("gui.astralysis.hunger_warning");
			int width = Minecraft.getInstance().font.width(text);
			graphics.textWithBackdrop(Minecraft.getInstance().font, text, -width / 2, -8, width, color);
			graphics.pose().popMatrix();
		});

		ModEntityModelLayers.registerModelLayers();

		EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntityTypes.ASTRAL_GOOP_BUNNY, AstralGoopBunnyEntityRenderer::new);
	}
}
