package io.github.misterslime.astralysis.entity;

import io.github.misterslime.astralysis.registry.ModEntityTypes;
import io.github.misterslime.astralysis.registry.ModItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

public class CureDart extends AbstractArrow {

	protected CureDart(EntityType<? extends AbstractArrow> type, Level level) {
		super(type, level);
	}

	public CureDart(final Level level, final double x, final double y, final double z, final ItemStack pickupItemStack, final @Nullable ItemStack firedFromWeapon) {
		//should be ModEntityTypes.CURE_DART
		super(EntityTypes.TRIDENT, x, y, z, level, pickupItemStack, firedFromWeapon);
	}

	public CureDart(final Level level, final LivingEntity owner, final ItemStack pickupItemStack, final @Nullable ItemStack firedFromWeapon) {
		//should be ModEntityTypes.CURE_DART
		super(EntityTypes.TRIDENT, owner, level, pickupItemStack, firedFromWeapon);
	}

	@Override
	protected ItemStack getDefaultPickupItem() {
		return new ItemStack(ModItems.CURE_DART);
	}
}
