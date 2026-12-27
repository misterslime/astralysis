package io.github.misterslime.astralysis.mixin;

import io.github.misterslime.astralysis.AstralysisAttributes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.level.gamerules.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FoodData.class)
public class FoodDataMixin {

	@Shadow
	private int tickTimer;

	@Shadow
	private int foodLevel;

	@Shadow
	private float saturationLevel;

	@Shadow
	private float exhaustionLevel;

	@Inject(method = "hasEnoughFood", at = @At("RETURN"), cancellable = true)
	private void alwaysSprint(CallbackInfoReturnable<Boolean> cir) {
		cir.setReturnValue(true);
	}

	@Inject(method = "tick", at = @At("HEAD"), cancellable = true)
	private void alwaysRegen(ServerPlayer player, CallbackInfo ci) {
		if (player.getAttributeValue(AstralysisAttributes.ASTRALYSIS) != 0.0F) {
			astralysisRegen(player);
			ci.cancel();
		}
	}

	@Unique
	private void astralysisRegen(ServerPlayer player) {
		FoodData foodData = (FoodData) (Object)this;
		ServerLevel level = player.level();
		Difficulty difficulty = level.getDifficulty();
		if (this.exhaustionLevel > 4.0F) {
			this.exhaustionLevel -= 4.0F;
			if (this.saturationLevel > 0.0F) {
				this.saturationLevel = Math.max(this.saturationLevel - 1.0F, 0.0F);
			} else if (difficulty != Difficulty.PEACEFUL) {
				this.foodLevel = Math.max(this.foodLevel - 1, 0);
			}
		}

		boolean naturalRegen = (Boolean)level.getGameRules().get(GameRules.NATURAL_HEALTH_REGENERATION);
		if (naturalRegen && this.saturationLevel > 0.0F && player.canHealNaturally() && this.foodLevel >= 6) {
			++this.tickTimer;
			if (this.tickTimer >= 10) {
				float saturationSpent = Math.min(this.saturationLevel, 6.0F);
				player.healNaturally(saturationSpent / 6.0F);
				foodData.addExhaustion(saturationSpent);
				this.tickTimer = 0;
			}
		} else if (naturalRegen && this.foodLevel >= 6 && player.canHealNaturally()) {
			++this.tickTimer;
			if (this.tickTimer >= 40) {
				player.healNaturally(1.0F);
				foodData.addExhaustion(6.0F);
				this.tickTimer = 0;
			}
		} else if (this.foodLevel <= 0) {
			++this.tickTimer;
			if (this.tickTimer >= 5) {
				if (player.getHealth() > 10.0F || difficulty == Difficulty.HARD || player.getHealth() > 1.0F && difficulty == Difficulty.NORMAL) {
					player.hurtServer(level, player.damageSources().starve(), 1.0F);
				}

				this.tickTimer = 0;
			}
		} else {
			this.tickTimer = 0;
		}
	}
}
