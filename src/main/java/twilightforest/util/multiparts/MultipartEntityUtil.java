package twilightforest.util.multiparts;

import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import tamaized.beanification.Component;
import twilightforest.network.UpdateTFMultipartPacket;

@Component
public class MultipartEntityUtil {

	public Entity sendDirtyMultipartEntityData(Entity entity) {
		if (entity.twilightforest$isMultipartEntity()) {
			UpdateTFMultipartPacket packet = new UpdateTFMultipartPacket(entity);
			for (ServerPlayer serverPlayer : PlayerLookup.tracking(entity))
				ServerPlayNetworking.send(serverPlayer, packet);
		}
		return entity;
	}

}
