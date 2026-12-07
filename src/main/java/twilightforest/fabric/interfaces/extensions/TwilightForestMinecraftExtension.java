package twilightforest.fabric.interfaces.extensions;

import net.minecraft.client.renderer.block.BlockModelResolver;
import org.jspecify.annotations.Nullable;
import twilightforest.fabric.util.MixinUtil;

public interface TwilightForestMinecraftExtension {

	default @Nullable BlockModelResolver twilightforest$getBlockModelResolver() {
		throw MixinUtil.createInjectionError(this.getClass(), TwilightForestMinecraftExtension.class);
	}
}
