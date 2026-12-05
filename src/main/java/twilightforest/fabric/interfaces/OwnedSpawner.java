package twilightforest.fabric.interfaces;

import com.mojang.datafixers.util.Either;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jspecify.annotations.Nullable;

public interface OwnedSpawner {

	@Nullable Either<BlockEntity, Entity> getOwner();
}
