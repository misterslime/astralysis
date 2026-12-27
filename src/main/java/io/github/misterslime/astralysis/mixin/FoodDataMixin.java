package io.github.misterslime.astralysis.mixin;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FoodData.class)
public class FoodDataMixin {

	@Inject(method = "hasEnoughFood", at = @At("RETURN"), cancellable = true)
	private void alwaysSprint(CallbackInfoReturnable<Boolean> cir) {
		cir.setReturnValue(true);
	}
}
