package io.github.misterslime.astralysis.mixin;

import io.github.misterslime.astralysis.registry.AstralysisAttributes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public class PlayerMixin {

	@Inject(method = "hasEnoughFoodToDoExhaustiveManoeuvres", at = @At("RETURN"), cancellable = true)
	private void alwaysSprintIfAstralysis(CallbackInfoReturnable<Boolean> cir) {
		Player player = (Player)(Object)this;

		if (player.getAttributeValue(AstralysisAttributes.ASTRALYSIS) != 0.0F) {
			cir.setReturnValue(true);
		}
	}

	@Inject(method = "createAttributes", at = @At("RETURN"))
	private static void addAstralysisAttribute(CallbackInfoReturnable<AttributeSupplier.Builder> cir) {
		cir.getReturnValue().add(AstralysisAttributes.ASTRALYSIS);
	}

	@Inject(method = "canEat", at = @At("RETURN"), cancellable = true)
	private void preventEatingIfAstralyzed(boolean canAlwaysEat, CallbackInfoReturnable<Boolean> cir) {
		Player player = (Player)(Object)this;

		if (player.getAttributeValue(AstralysisAttributes.ASTRALYSIS) != 0.0F) {
			cir.setReturnValue(false);
		}
	}

	@Inject(method = "killedEntity", at = @At("HEAD"))
	private void onKillEntity(ServerLevel level, LivingEntity entity, DamageSource source, CallbackInfoReturnable<Boolean> cir) {
		Player player = (Player)(Object)this;

		if (player.getAttributeValue(AstralysisAttributes.ASTRALYSIS) != 0.0F) {
			player.getFoodData().eat(4, 0.5F);
		}
	}
}
