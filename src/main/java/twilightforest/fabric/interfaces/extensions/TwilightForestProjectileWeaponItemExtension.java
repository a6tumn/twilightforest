package twilightforest.fabric.interfaces.extensions;

import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;

public interface TwilightForestProjectileWeaponItemExtension {

	default AbstractArrow twilightforest$customArrow(AbstractArrow arrow, ItemStack projectileStack, ItemStack weaponStack) {
		return arrow;
	}
}
