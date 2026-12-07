package twilightforest.fabric.mixin;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import org.jspecify.annotations.Nullable;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.fabric.util.PartEntity;

@Mixin(ServerPlayer.class)
abstract class ServerPlayerMixin {

	@Shadow
	private @Nullable Entity camera;

	@Inject(
		method = "setCamera(Lnet/minecraft/world/entity/Entity;)V",
		at = @At(
			value = "FIELD",
			target = "Lnet/minecraft/server/level/ServerPlayer;camera:Lnet/minecraft/world/entity/Entity;",
			opcode = Opcodes.PUTFIELD,
			ordinal = 0
		),
		allow = 1
	)
	private void tf$setCamera(
		Entity newCamera,
		CallbackInfo ci
	) {
		while (this.camera instanceof PartEntity<?> partEntity)
			this.camera = partEntity.getParent();
	}
}
