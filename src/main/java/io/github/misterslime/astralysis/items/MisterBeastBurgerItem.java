package io.github.misterslime.astralysis.items;

import io.github.misterslime.astralysis.entity.AstralysisablePlayer;
import io.github.misterslime.astralysis.registry.ModAttributes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

public class MisterBeastBurgerItem extends Item {
	public MisterBeastBurgerItem(Properties properties) {
		super(properties);
	}

	@Override
	public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
		//has to be a player with astralysis
		if(owner instanceof Player player
			&& player instanceof AstralysisablePlayer astraPlayer
			&& player.getAttributeValue(ModAttributes.ASTRALYSIS) != 0.0F
			//this item has to be either the mainhand, or the offhand without a burger in mainhand
			&&  (slot == EquipmentSlot.MAINHAND ||
				(slot == EquipmentSlot.OFFHAND && !(player.getMainHandItem().getItem() instanceof MisterBeastBurgerItem))))
		{
			//attempt to feed the beast
			astraPlayer.chargeBeastBurger();
		}
		super.inventoryTick(itemStack, level, owner, slot);
	}
}
