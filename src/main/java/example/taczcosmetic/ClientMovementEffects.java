package example.taczcosmetic;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Cosmetic-only camera roll. It does not change player rotation, movement,
 * weapon state, aiming, firing, or projectile behavior.
 */
@Mod.EventBusSubscriber(modid = TaCZCosmeticAddon.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class ClientMovementEffects {
    private static boolean wasGrounded = true;
    private static float runPhase = 0.0F;
    private static float currentRoll = 0.0F;
    private static float pulse = 0.0F;
    private static float targetPulse = 0.0F;

    private ClientMovementEffects() {}

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null || mc.level == null || !CosmeticConfig.ENABLED.get()) {
            reset();
            return;
        }

        boolean grounded = player.onGround();
        boolean moving = player.input != null
                && (Math.abs(player.input.forwardImpulse) > 0.01F
                || Math.abs(player.input.leftImpulse) > 0.01F);

        if (CosmeticConfig.JUMP_LANDING.get()) {
            if (wasGrounded && !grounded && player.getDeltaMovement().y > 0.0D) {
                targetPulse = -0.7F;
            } else if (!wasGrounded && grounded) {
                targetPulse = 1.0F;
            }
        }

        if (CosmeticConfig.RUN_SWAY.get() && grounded && moving) {
            runPhase += player.isSprinting() ? 0.22F : 0.16F;
            if (runPhase > (float)(Math.PI * 2.0D)) runPhase -= (float)(Math.PI * 2.0D);
        } else {
            runPhase *= 0.82F;
        }

        pulse += (targetPulse - pulse) * 0.28F;
        targetPulse *= 0.72F;
        wasGrounded = grounded;
    }

    @SubscribeEvent
    public static void onCameraAngles(ViewportEvent.ComputeCameraAngles event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || !CosmeticConfig.ENABLED.get()) return;

        float intensity = CosmeticConfig.INTENSITY.get().floatValue();
        float run = 0.0F;
        if (CosmeticConfig.RUN_SWAY.get()) {
            run = (float)Math.sin(runPhase) * 0.28F;
        }
        float landing = CosmeticConfig.JUMP_LANDING.get() ? pulse * 0.45F : 0.0F;

        // Roll only: no yaw/pitch changes, so view direction and aim direction stay unchanged.
        float desired = (run + landing) * intensity;
        currentRoll += (desired - currentRoll) * 0.35F;
        event.setRoll(event.getRoll() + currentRoll);
    }

    private static void reset() {
        wasGrounded = true;
        runPhase = 0.0F;
        currentRoll = 0.0F;
        pulse = 0.0F;
        targetPulse = 0.0F;
    }
}
