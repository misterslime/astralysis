package io.github.misterslime.astralysis.mixin.client;

import io.github.misterslime.astralysis.client.entity.MiniGolemEntityRenderer;
import io.github.misterslime.astralysis.registry.AstralysisAttributes;
import io.github.misterslime.astralysis.registry.ModEntityTypes;
import net.minecraft.client.Options;
import net.minecraft.client.gui.Font;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MapRenderer;
import net.minecraft.client.renderer.PlayerSkinRenderCache;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.resources.model.EquipmentAssetManager;
import net.minecraft.client.resources.model.sprite.AtlasManager;
import net.minecraft.client.resources.palette.PalettedTextureManager;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;
import java.util.function.Supplier;

@Mixin(EntityRenderDispatcher.class)
public class EntityRenderDispatcherMixin {

	@Shadow
	private Map<EntityType<?>, EntityRenderer<?, ?>> renderers;


	@Inject(method = "getRenderer", at = @At("HEAD"), cancellable = true)
	private  <T extends Entity> void replaceEntityRenderer(T entity, CallbackInfoReturnable<EntityRenderer<? super T, ?>> cir) {

		if (entity instanceof AbstractClientPlayer player &&
			player.getAttributeValue(AstralysisAttributes.ASTRALYSIS) != 0.0F) {

			cir.setReturnValue((EntityRenderer<? super T, ?>)this.renderers.get(ModEntityTypes.MINI_GOLEM));
			cir.cancel();
		}
	}
}
