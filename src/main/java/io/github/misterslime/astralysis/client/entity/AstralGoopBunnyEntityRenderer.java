package io.github.misterslime.astralysis.client.entity;

import io.github.misterslime.astralysis.Astralysis;
import io.github.misterslime.astralysis.client.registry.ModEntityModelLayers;
import io.github.misterslime.astralysis.entity.AstralGoopBunnyEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

public class AstralGoopBunnyEntityRenderer extends HumanoidMobRenderer<AstralGoopBunnyEntity, AstralGoopBunnyEntityRenderState, AstralGoopBunnyEntityModel> {
	private static final Identifier TEXTURE =  Identifier.fromNamespaceAndPath(Astralysis.ID, "textures/entity/astralysis.png");

	public AstralGoopBunnyEntityRenderer(EntityRendererProvider.Context context) {
		super(context, new AstralGoopBunnyEntityModel(context.bakeLayer(ModEntityModelLayers.ASTRAL_GOOP_BUNNY)), 0.375f); // 0.375 shadow radius
	}

	@Override
	public @NonNull AstralGoopBunnyEntityRenderState createRenderState() {
		return new AstralGoopBunnyEntityRenderState();
	}

	@Override
	public @NonNull Identifier getTextureLocation(AstralGoopBunnyEntityRenderState state) {
		return TEXTURE;
	}

	/*@Override
	protected boolean shouldShowName(LivingEntity entity, double distanceToCameraSq) {
		assert Minecraft.getInstance().player != null;
		return entity.getUUID() != Minecraft.getInstance().player.getUUID();
	}*/
}
