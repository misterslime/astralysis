package io.github.misterslime.astralysis.mixin;

import net.minecraft.world.entity.WalkAnimationState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(WalkAnimationState.class)
public interface WalkAnimationStateAccessor {

	@Accessor("speedOld")
	float astralysis$getSpeedOld();

	@Accessor("speedOld")
	void astralysis$setSpeedOld(float value);

	@Accessor("speed")
	float astralysis$getSpeed();

	@Accessor("speed")
	void astralysis$setSpeed(float value);

	@Accessor("position")
	float astralysis$getPosition();

	@Accessor("position")
	void astralysis$setPosition(float value);

	@Accessor("positionScale")
	float astralysis$getPositionScale();

	@Accessor("positionScale")
	void astralysis$setPositionScale(float value);
}
