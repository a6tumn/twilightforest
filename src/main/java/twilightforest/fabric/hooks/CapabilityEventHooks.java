package twilightforest.fabric.hooks;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import twilightforest.init.TFDataAttachments;

public class CapabilityEventHooks {

	public static void updateShields(Entity entity) {
		if (entity instanceof LivingEntity living && !living.level().isClientSide() && living.hasAttached(TFDataAttachments.FORTIFICATION_SHIELDS)) {
			entity.getAttachedOrCreate(TFDataAttachments.FORTIFICATION_SHIELDS).tick(living);
		}
	}

	public static void updatePlayerCaps(Player player) {
		if (player.getAttachedOrCreate(TFDataAttachments.FEATHER_FAN)) {
			player.setIgnoreFallDamageFromCurrentImpulse(true, player.position());
			player.currentImpulseImpactPos = player.position();

			if (player.onGround() || player.isSwimming() || player.isInWater()) {
				player.setAttached(TFDataAttachments.FEATHER_FAN, false);
			}
		}
		player.getAttachedOrCreate(TFDataAttachments.YETI_THROWING).tick(player);
		player.getAttachedOrCreate(TFDataAttachments.TF_PORTAL_COOLDOWN).tick(player);
	}
}
