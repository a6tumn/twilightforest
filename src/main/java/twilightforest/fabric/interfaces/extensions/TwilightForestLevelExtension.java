package twilightforest.fabric.interfaces.extensions;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import twilightforest.fabric.util.MixinUtil;
import twilightforest.fabric.util.PartEntity;

public interface TwilightForestLevelExtension {

	default Int2ObjectMap<PartEntity<?>> twilightforest$getPartEntityMap() {
		throw MixinUtil.createInjectionError(this.getClass(), TwilightForestLevelExtension.class);
	}
}
