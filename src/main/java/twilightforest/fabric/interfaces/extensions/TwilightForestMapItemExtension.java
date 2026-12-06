package twilightforest.fabric.interfaces.extensions;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import org.jspecify.annotations.Nullable;

public interface TwilightForestMapItemExtension {

	default @Nullable MapItemSavedData twilightforest$getCustomMapData(final ItemStack itemStack, final Level level) {
		MapId id = itemStack.get(DataComponents.MAP_ID);
		return MapItem.getSavedData(id, level);
	}
}
