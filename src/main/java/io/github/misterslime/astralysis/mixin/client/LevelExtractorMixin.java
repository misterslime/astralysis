package io.github.misterslime.astralysis.mixin.client;

import io.github.misterslime.astralysis.registry.AstralysisAttributes;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.extract.LevelExtractor;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelExtractor.class)
public class LevelExtractorMixin {


	@Final
	@Shadow
	private Minecraft minecraft;

	// prevent a crash when player renderer is replaced
	@Inject(method = "extractPlayerState", at = @At("HEAD"), cancellable = true)
	public void cancelPlayerRenderingIfAstralysised(Camera camera, DeltaTracker deltaTracker, float worldPartialTicks, PlayerRenderState state, CallbackInfo ci) {
		LocalPlayer player = this.minecraft.player;

		if (player != null && player.getAttributeValue(AstralysisAttributes.ASTRALYSIS) != 0.0F) {
			ci.cancel();
		}
	}
}
