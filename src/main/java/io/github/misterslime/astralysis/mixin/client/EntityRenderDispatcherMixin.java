package io.github.misterslime.astralysis.mixin.client;

import io.github.misterslime.astralysis.mixin.LivingEntityAccessor;
import io.github.misterslime.astralysis.mixin.SwingStateAccessor;
import io.github.misterslime.astralysis.mixin.WalkAnimationStateAccessor;
import io.github.misterslime.astralysis.registry.ModAttributes;
import io.github.misterslime.astralysis.registry.ModEntityTypes;
import net.minecraft.CrashReport;
import net.minecraft.CrashReportCategory;
import net.minecraft.ReportedException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;
import java.util.UUID;

@Mixin(EntityRenderDispatcher.class)
public abstract class EntityRenderDispatcherMixin {

	@Shadow
	private Map<EntityType<?>, EntityRenderer<?, ?>> renderers;

	@Shadow
	protected abstract <S extends EntityRenderState> CrashReportCategory fillRendererDetails(final EntityRenderer<?, S> renderer, final CrashReport report);

	// create a dummy entity of the astralysis transformation type and then move it to the exact position and rotation of the player
	// then get and extract its renderer
	@Inject(method = "extractEntity", at = @At("HEAD"), cancellable = true)
	private <E extends Entity> void extractAstralysisPlayerEntity(E entity, float partialTicks, CallbackInfoReturnable<EntityRenderState> cir) {
		if(!(entity instanceof AbstractClientPlayer player) ||
			player.getAttributeValue(ModAttributes.ASTRALYSIS) == 0.0F)
			return;

		Minecraft minecraft = Minecraft.getInstance();
		if (minecraft.level == null)
			return;

		LivingEntity dummy = ModEntityTypes.ASTRAL_GOOP_BUNNY.create(minecraft.level, EntitySpawnReason.SPAWNER);

		if(dummy == null)
			return;

		// if the id is negative it never touches any of the entities that exist
		dummy.setId(-1 * entity.getId());

		UUID oldUuid = dummy.getUUID();

		dummy.setUUID(player.getUUID());

		dummy.tickCount = player.tickCount;

		dummy.snapTo(player.getX(), player.getY(), player.getZ(), player.getYRot(), player.getXRot());
		dummy.xOld = player.xOld;
		dummy.yOld = player.yOld;
		dummy.zOld = player.zOld;
		dummy.yRotO = player.yRotO;
		dummy.xRotO = player.xRotO;
		dummy.yHeadRot = player.yHeadRot;
		dummy.yHeadRotO = player.yHeadRotO;
		dummy.yBodyRot = player.yBodyRot;
		dummy.yBodyRotO = player.yBodyRotO;

		dummy.deathTime = player.deathTime;
		dummy.hurtTime = player.hurtTime;

		dummy.setPose(player.getPose());
		dummy.setCustomName(player.getDisplayName());
		dummy.setSprinting(player.isSprinting());
		dummy.setInvisible(player.isInvisible());

		if (player.isSleeping() && player.getSleepingPos().isPresent())
			dummy.startSleeping(player.getSleepingPos().get());

		((SwingStateAccessor)(((LivingEntityAccessor) dummy).astralysis$getSwingState())).astralysis$setCurrentSwing(player.getCurrentSwing());
		((SwingStateAccessor)(((LivingEntityAccessor) dummy).astralysis$getSwingState())).astralysis$setTicks(((SwingStateAccessor)(((LivingEntityAccessor) player).astralysis$getSwingState())).astralysis$getTicks());
		((SwingStateAccessor)(((LivingEntityAccessor) dummy).astralysis$getSwingState())).astralysis$setOldAnimation(((SwingStateAccessor)(((LivingEntityAccessor) player).astralysis$getSwingState())).astralysis$getOldAnimation());
		((SwingStateAccessor)(((LivingEntityAccessor) dummy).astralysis$getSwingState())).astralysis$setAnimation(((SwingStateAccessor)(((LivingEntityAccessor) player).astralysis$getSwingState())).astralysis$getAnimation());

		((WalkAnimationStateAccessor) dummy.walkAnimation).astralysis$setSpeedOld(((WalkAnimationStateAccessor) player.walkAnimation).astralysis$getSpeedOld());
		((WalkAnimationStateAccessor) dummy.walkAnimation).astralysis$setSpeed(((WalkAnimationStateAccessor) player.walkAnimation).astralysis$getSpeed());
		((WalkAnimationStateAccessor) dummy.walkAnimation).astralysis$setPosition(((WalkAnimationStateAccessor) player.walkAnimation).astralysis$getPosition());
		((WalkAnimationStateAccessor) dummy.walkAnimation).astralysis$setPositionScale(((WalkAnimationStateAccessor) player.walkAnimation).astralysis$getPositionScale());

		EntityRenderer<LivingEntity, EntityRenderState> renderer = (EntityRenderer<LivingEntity, EntityRenderState>)this.renderers.get(ModEntityTypes.ASTRAL_GOOP_BUNNY);

		try {
			EntityRenderState renderState = renderer.createRenderState();
			renderer.extractRenderState(dummy, renderState, partialTicks);
			dummy.setUUID(oldUuid);
			cir.setReturnValue(renderState);
		} catch (Throwable t) {
			CrashReport report = CrashReport.forThrowable(t, "Extracting render state for an astralysis transformed player!");
			CrashReportCategory entityCat = report.addCategory("Entity being extracted");
			entity.fillCrashReportCategory(entityCat);
			CrashReportCategory rendererCategory = this.fillRendererDetails(renderer, report);
			rendererCategory.setDetail("Delta", partialTicks);
			throw new ReportedException(report);
		}

	}
}
