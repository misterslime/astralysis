package io.github.misterslime.astralysis.mixin.client;

import io.github.misterslime.astralysis.client.entity.MiniGolemEntityRenderer;
import io.github.misterslime.astralysis.registry.AstralysisAttributes;
import io.github.misterslime.astralysis.registry.ModEntityTypes;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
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

@Mixin(EntityRenderDispatcher.class)
public class EntityRenderDispatcherMixin {

	@Shadow
	private Map<EntityType<?>, EntityRenderer<?, ?>> renderers;

	@Inject(method = "getRenderer", at = @At("RETURN"), cancellable = true)
	private  <T extends Entity> void replaceEntityRenderer(T entity, CallbackInfoReturnable<EntityRenderer<? super T, ?>> cir) {
		//cir.setReturnValue((EntityRenderer<? super T, ?>)this.renderers.get(ModEntityTypes.MINI_GOLEM));

		/*EntityRenderer<? super T, ?> renderer = (EntityRenderer<? super T, ?>)(switch (entity) {
			case AbstractClientPlayer player -> this.renderers.get(ModEntityTypes.MINI_GOLEM);
			default -> null;
		});

		if (renderer != null) {
			cir.setReturnValue((EntityRenderer<? super T, ?>)this.renderers.get(ModEntityTypes.MINI_GOLEM));
		}*/
	}

	@Unique
	@Nullable
	private MiniGolemEntityRenderer getAbstractRenderer(AbstractClientPlayer player) {
		if (player.getAttributeValue(AstralysisAttributes.ASTRALYSIS) != 0.0F) {
			return (MiniGolemEntityRenderer) this.renderers.get(ModEntityTypes.MINI_GOLEM);
		}

		return null;
	}
}
