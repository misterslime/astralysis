package io.github.misterslime.astralysis.mixin;

import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LivingEntity.SwingState.class)
public interface SwingStateAccessor {

	@Accessor("currentSwing")
	LivingEntity.SwingDescription astralysis$getCurrentSwing();

	@Accessor("currentSwing")
	void astralysis$setCurrentSwing(LivingEntity.SwingDescription value);

	@Accessor("ticks")
	int astralysis$getTicks();

	@Accessor("ticks")
	void astralysis$setTicks(int value);

	@Accessor("oldAnimation")
	float astralysis$getOldAnimation();

	@Accessor("oldAnimation")
	void astralysis$setOldAnimation(float value);

	@Accessor("animation")
	float astralysis$getAnimation();

	@Accessor("animation")
	void astralysis$setAnimation(float value);
}
