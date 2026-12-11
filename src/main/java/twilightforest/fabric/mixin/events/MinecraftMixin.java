package twilightforest.fabric.mixin.events;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import twilightforest.fabric.TFClientEvents;

@Mixin(Minecraft.class)
abstract class MinecraftMixin {

	@WrapOperation(
		method = "renderFrame(Z)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/client/renderer/GameRenderer;render()V"
		),
		allow = 1
	)
	private void tf$renderFrame(
		GameRenderer instance,
		Operation<Void> original
	) {
		TFClientEvents.RENDER_FRAME_PRE.invoker().renderFramePre();
		original.call(instance);
		TFClientEvents.RENDER_FRAME_POST.invoker().renderFramePost();
	}
}
