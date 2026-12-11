package twilightforest.fabric;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;

@Environment(EnvType.CLIENT)
public final class TFClientEvents {

	public static final Event<MovementInputUpdate> MOVEMENT_INPUT_UPDATE = EventFactory.create(MovementInputUpdate.class, EventFactory.Behavior.INVOKE_ALL);
	public interface MovementInputUpdate { void movementInputUpdate(Player player, ClientInput movementInput); }

	public static final Event<InputKey> INPUT_KEY = EventFactory.create(InputKey.class, EventFactory.Behavior.INVOKE_ALL);
	public interface InputKey { void inputKey(KeyEvent keyEvent, int action); }

	public static final Event<RenderArm> RENDER_ARM = EventFactory.create(RenderArm.class, EventFactory.Behavior.INVOKE_ALL);
	public interface RenderArm { void renderArm(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, PlayerRenderState renderState, HumanoidArm arm); }

	public static final Event<RenderFramePre> RENDER_FRAME_PRE = EventFactory.create(RenderFramePre.class, EventFactory.Behavior.INVOKE_ALL);
	public interface RenderFramePre { void renderFramePre(); }

	public static final Event<RenderFramePost> RENDER_FRAME_POST = EventFactory.create(RenderFramePost.class, EventFactory.Behavior.INVOKE_ALL);
	public interface RenderFramePost { void renderFramePost(); }
}
