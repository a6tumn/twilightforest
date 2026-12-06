package twilightforest.fabric.mixin.extensions;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
abstract class LivingEntityMixin extends Entity {

	@Shadow
	public abstract ItemStack getItemInHand(InteractionHand hand);

	@Shadow
	public abstract InteractionHand getUsedItemHand();

	@Shadow
	protected ItemStack useItem;

	@Shadow
	public abstract boolean isUsingItem();

	@Shadow
	protected abstract void updateUsingItem(ItemStack useItem);

	@Shadow
	public abstract void stopUsingItem();

	public LivingEntityMixin(EntityType<?> type, Level level) {
		super(type, level);
	}

	@ModifyExpressionValue(
		method = "handleOnClimbable(Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/state/BlockState;is(Ljava/lang/Object;)Z"
		),
		allow = 1
	)
	private boolean tf$handleOnClimbable(boolean original) {
		return this.getInBlockState().twilightforest$isScaffolding((LivingEntity) (Object) this);
	}

	@Inject(
		method = "checkFallDamage(DZLnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;)V",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/server/level/ServerLevel;sendParticles(Lnet/minecraft/core/particles/ParticleOptions;DDDIDDDD)I"
		),
		cancellable = true,
		allow = 1
	)
	private void tf$checkFallDamage(
		double ya,
		boolean onGround,
		BlockState onState,
		BlockPos pos,
		CallbackInfo ci,
		@Local(name = "level") ServerLevel level,
		@Local(name = "particles") int particles
	) {
		if (onState.twilightforest$addLandingEffects(level, pos, onState, (LivingEntity) (Object) this, particles))
			ci.cancel();
	}

	@WrapMethod(
		method = "updatingUsingItem()V",
		allow = 1
	)
	private void tf$updatingUsingItem(Operation<Void> original) {
		if (this.isUsingItem()) {
			ItemStack itemStack = this.getItemInHand(this.getUsedItemHand());
			if (!this.useItem.isEmpty() && !itemStack.isEmpty() && this.useItem.getItem().twilightforest$canContinueUsing(this.useItem, itemStack))
				this.useItem = itemStack;

			if (itemStack == this.useItem)
				this.updateUsingItem(this.useItem);
			else
				this.stopUsingItem();
		}
	}
}
