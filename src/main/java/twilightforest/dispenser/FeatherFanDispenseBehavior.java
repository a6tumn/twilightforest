package twilightforest.dispenser;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import tamaized.beanification.Autowired;
import tamaized.beanification.BeanContext;
import tamaized.beanification.Component;
import tamaized.beanification.Configurable;
import twilightforest.action.PeacockFeatherFanAction;

@Component
public class FeatherFanDispenseBehavior implements DispenseBehavior {

	public static final MapCodec<FeatherFanDispenseBehavior> MAP_CODEC = MapCodec.unit(BeanContext.injectLazy(FeatherFanDispenseBehavior.class)); // FIXME 26.4

	@Autowired
	private PeacockFeatherFanAction peacockFeatherFanAction;

	@Override
	public DispenseResult execute(BlockSource source, ItemStack stack) {
		ServerLevel level = source.level();
		int fanned = peacockFeatherFanAction.fan(level, source.center(), source.state().getValue(DispenserBlock.FACING).getUnitVec3(), stack);
		stack.hurtAndBreak(fanned + 1, level, null, _ -> {});
		return DispenseResult.success(stack);
	}

	@Override
	public void playSuccessSound(BlockSource source) {
		peacockFeatherFanAction.playWhoosh(source.level(), source.pos(), SoundSource.BLOCKS);
	}

	//Particle woooosh
	@Override
	public void playAnimation(BlockSource source, Direction direction) {
		peacockFeatherFanAction.spawnParticles(source.level(), source.center(), direction.getUnitVec3());
	}

	@Override
	public MapCodec<? extends DispenseBehavior> codec() {
		return MAP_CODEC;
	}
}
