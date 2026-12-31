package io.github.misterslime.astralysis.client.entity;

import io.github.misterslime.astralysis.Astralysis;
import io.github.misterslime.astralysis.client.registry.ModEntityModelLayers;
import io.github.misterslime.astralysis.entity.MiniGolemEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import org.jspecify.annotations.NonNull;

public class MiniGolemEntityRenderer extends HumanoidMobRenderer<MiniGolemEntity, MiniGolemEntityRenderState, MiniGolemEntityModel> {
	private static final Identifier TEXTURE =  Identifier.fromNamespaceAndPath(Astralysis.ID, "textures/entity/mini_golem.png");

	public MiniGolemEntityRenderer(EntityRendererProvider.Context context) {
		super(context, new MiniGolemEntityModel(context.bakeLayer(ModEntityModelLayers.MINI_GOLEM)), 0.375f); // 0.375 shadow radius
	}

	@Override
	public @NonNull MiniGolemEntityRenderState createRenderState() {
		return new MiniGolemEntityRenderState();
	}

	@Override
	public @NonNull Identifier getTextureLocation(MiniGolemEntityRenderState state) {
		return TEXTURE;
	}

	/*@Override
	protected boolean shouldShowName(LivingEntity entity, double distanceToCameraSq) {
		assert Minecraft.getInstance().player != null;
		return entity.getUUID() != Minecraft.getInstance().player.getUUID();
	}*/
}
