package twilightforest.fabric.interfaces.extensions;

import org.jspecify.annotations.Nullable;
import twilightforest.fabric.util.PartEntity;

public interface TwilightForestEntityExtension {

	default boolean twilightforest$isMultipartEntity() {
		return false;
	}

	default PartEntity<?> @Nullable [] twilightforest$getParts() {
		return null;
	}
}
