package io.github.misterslime.astralysis.items;

import io.github.misterslime.astralysis.entity.AstralysisablePlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class SelfCureItem extends Item {
	public SelfCureItem(Properties props) {
		super(props);
	}

	@Override
	public ItemStack finishUsingItem(final ItemStack itemStack, final Level level, final LivingEntity entity) {
		if(entity instanceof Player player && player instanceof AstralysisablePlayer astralsisPlayer) {
			astralsisPlayer.deastralysize();
		}

		return super.finishUsingItem(itemStack, level, entity);
	}
}
