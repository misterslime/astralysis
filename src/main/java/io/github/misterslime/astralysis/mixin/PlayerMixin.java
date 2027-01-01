package io.github.misterslime.astralysis.mixin;

import io.github.misterslime.astralysis.entity.AstralysisablePlayer;
import io.github.misterslime.astralysis.items.SelfCureItem;
import io.github.misterslime.astralysis.registry.ModAttributes;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@Mixin(Player.class)
public class PlayerMixin implements AstralysisablePlayer {

	//an easily settable value to determine the goop colors
	private int astralysisTextureID = 0;

	//stores ticks spent holding a mister beast burger
	private int burgerTicks = 0;
	//ticks until the burger will feed the player
	private final int BURGER_TICKS_UNTIL_FED = 100;

	//every Astralysis attribute needs a value and a path
	public record AttributeData(double value, String path, AttributeModifier.Operation operation) {}

	private final AttributeData ASTRALYSIS_ATTRIBUTE = new AttributeData(1.0, "effect.astralysis.transform", AttributeModifier.Operation.ADD_VALUE);
	private final AttributeData ATTACK_DAMAGE_ATTRIBUTE = new AttributeData(5.0, "effect.astralysis.strength", AttributeModifier.Operation.ADD_VALUE);
	private final AttributeData ATTACK_SPEED_ATTRIBUTE = new AttributeData(-2.4, "effect.astralysis.attack_speed", AttributeModifier.Operation.ADD_VALUE);
	private final AttributeData ARMOR_ATTRIBUTE = new AttributeData(10.0, "effect.astralysis.armor", AttributeModifier.Operation.ADD_VALUE);
	private final AttributeData TOUGHNESS_ATTRIBUTE = new AttributeData(3.0, "effect.astralysis.toughness", AttributeModifier.Operation.ADD_VALUE);
	private final AttributeData SCALE_ATTRIBUTE = new AttributeData(0.25, "effect.astralysis.scale", AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
	private final AttributeData SAFE_FALL_DISTANCE_ATTRIBUTE = new AttributeData(10, "effect.astralysis.safe_fall_distance", AttributeModifier.Operation.ADD_VALUE);
	private final AttributeData FALL_DAMAGE_MULT_ATTRIBUTE = new AttributeData(-0.9, "effect.astralysis.fall_resistance", AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
	private final AttributeData OXYGEN_ATTRIBUTE = new AttributeData(1024, "effect.astralysis.oxygen", AttributeModifier.Operation.ADD_VALUE);

	private Map<AttributeInstance, AttributeData> getAttributes() {
		Player player = (Player)(Object)this;

		return Map.of(
			player.getAttribute(ModAttributes.ASTRALYSIS),ASTRALYSIS_ATTRIBUTE,
			player.getAttribute(Attributes.ATTACK_DAMAGE),ATTACK_DAMAGE_ATTRIBUTE,
			player.getAttribute(Attributes.ATTACK_SPEED),ATTACK_SPEED_ATTRIBUTE,
			player.getAttribute(Attributes.ARMOR),ARMOR_ATTRIBUTE,
			player.getAttribute(Attributes.ARMOR_TOUGHNESS),TOUGHNESS_ATTRIBUTE,
			player.getAttribute(Attributes.SCALE),SCALE_ATTRIBUTE,
			player.getAttribute(Attributes.SAFE_FALL_DISTANCE),SAFE_FALL_DISTANCE_ATTRIBUTE,
			player.getAttribute(Attributes.FALL_DAMAGE_MULTIPLIER),FALL_DAMAGE_MULT_ATTRIBUTE,
			player.getAttribute(Attributes.OXYGEN_BONUS),OXYGEN_ATTRIBUTE
		);
	}

	@Override
	public void setAstralTextureID(int id) {
		astralysisTextureID = id;
	}
	@Override
	public int getAstralTextureID() {
		return astralysisTextureID;
	}

	//transformation go brrr
	@Override
	public void astralysize() {
		//get all the astralysis attributes we could ever want or need
		Map<AttributeInstance, AttributeData> attributes = getAttributes();

		//add all the attributes yay yippee
		boolean valueChanged = false;
		for(AttributeInstance attribute : attributes.keySet()) {
			if(attribute == null) continue;

			AttributeModifier attributeModifier =
				new AttributeModifier(
					Identifier.withDefaultNamespace(attributes.get(attribute).path()),
					attributes.get(attribute).value(),
					attributes.get(attribute).operation()
				);

			if (!attribute.hasModifier(Identifier.withDefaultNamespace(attributes.get(attribute).path()))) {
				attribute.addPermanentModifier(attributeModifier);
				valueChanged = true;
			}
		}

		//would be cute if the transformation did other stuff like playing a sound or making particles or something
		//like... poof!
		//omg wait what if we make it super sparkly and pretty and bubbles show up and it's awesome.....
		if (valueChanged) {
			//if we wanna do any of that, we can do that here
		}
	}

	//detransformation go brrr
	@Override
	public void deastralysize() {
		//get all the astralysis attributes we could ever want or need
		Map<AttributeInstance, AttributeData> attributes = getAttributes();

		//remove all the attributes because we hate fun
		boolean valueChanged = false;
		for(AttributeInstance attribute : attributes.keySet()) {
			if(attribute == null) continue;

			if(attribute.removeModifier(Identifier.withDefaultNamespace(attributes.get(attribute).path()))) {
				valueChanged = true;
			}
		}

		//would be cute if the detransformation did other stuff like playing a sound or making particles or something
		//like... poof!
		if (valueChanged) {
			//if we wanna do any of that, we can do that here
		}
	}

	//code for when the beast burger tries to feed the player
	@Override
	public void chargeBeastBurger() {
		if(++burgerTicks >= BURGER_TICKS_UNTIL_FED) {
			burgerTicks = burgerTicks % BURGER_TICKS_UNTIL_FED;
			Player player = (Player)(Object)this;

			player.getFoodData().setFoodLevel(player.getFoodData().getFoodLevel() + 1);
			player.getFoodData().setSaturation(player.getFoodData().getSaturationLevel() + 1);
		}
	}

	@Inject(method = "hasEnoughFoodToDoExhaustiveManoeuvres", at = @At("RETURN"), cancellable = true)
	private void alwaysSprintIfAstralysis(CallbackInfoReturnable<Boolean> cir) {
		Player player = (Player)(Object)this;

		if (player.getAttributeValue(ModAttributes.ASTRALYSIS) != 0.0F) {
			cir.setReturnValue(true);
		}
	}

	@Inject(method = "createAttributes", at = @At("RETURN"))
	private static void addAstralysisAttribute(CallbackInfoReturnable<AttributeSupplier.Builder> cir) {
		cir.getReturnValue().add(ModAttributes.ASTRALYSIS);
	}

	@Inject(method = "canEat", at = @At("RETURN"), cancellable = true)
	private void preventEatingIfAstralyzed(boolean canAlwaysEat, CallbackInfoReturnable<Boolean> cir) {
		Player player = (Player)(Object)this;

		if (player.getAttributeValue(ModAttributes.ASTRALYSIS) != 0.0F) {
			//normally false, but if it's a cure we're trying to eat, then it's allowed
			cir.setReturnValue(ummButWeCanEatTheCures(player));
		}
	}

	private boolean ummButWeCanEatTheCures(Player player) {
		if(player.getMainHandItem() != ItemStack.EMPTY)
		{
			//if we have smth in our main, it HAS to be a cure or else we cant eat at all
			//we could probably write more lenient code but like im sleepy and lazy and a chud and ---*gunshots*
			if(player.getMainHandItem().getItem() instanceof SelfCureItem)
				return true;
			return false;
		}
		//mainhand empty means checking offhand for a cure!
		else if(player.getOffhandItem() != ItemStack.EMPTY && player.getOffhandItem().getItem() instanceof SelfCureItem)
			return true;
		return false;
	}

	@Inject(method = "killedEntity", at = @At("HEAD"))
	private void onKillEntity(ServerLevel level, LivingEntity entity, DamageSource source, CallbackInfoReturnable<Boolean> cir) {
		Player player = (Player)(Object)this;

		if (player.getAttributeValue(ModAttributes.ASTRALYSIS) != 0.0F) {
			player.getFoodData().eat(4, 0.5F);
		}
	}
}
