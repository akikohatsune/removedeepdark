/*
 * ==============================================================================
 * RemoveDeepDark
 * Note: This code is un-obfuscated (open source). You can view, contribute,
 * or fetch the full source code on GitHub:
 * https://github.com/akikohatsune/removedeepdark
 * ==============================================================================
 */

package apple.kaaiyuki.client.mixin;

import apple.kaaiyuki.client.state.WardenNotificationState;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.environment.DarknessFogEnvironment;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Prevents Darkness fog activation in MC 26.1+ by cancelling setupFog entirely.
 */
@Mixin(value = DarknessFogEnvironment.class, remap = true)
public class DarknessFogMixin {
	/**
	 * Cancels Darkness fog setup so environmental fog start/end are never shrunk down to 15 blocks.
	 */
	@Inject(method = "setupFog", at = @At("HEAD"), cancellable = true, require = 0)
	private void cancelDarknessFogSetup(FogData fogData, Camera camera, ClientLevel level, float renderDistance, DeltaTracker deltaTracker, CallbackInfo ci) {
		if (WardenNotificationState.isModEnabled()) {
			ci.cancel();
		}
	}

	/**
	 * Prevents Darkness from modifying darkness multiplier in fog calculations.
	 */
	@Inject(method = "getModifiedDarkness", at = @At("HEAD"), cancellable = true, require = 0)
	private void preventDarknessModification(LivingEntity entity, float currentDarkness, float partialTick, CallbackInfoReturnable<Float> cir) {
		if (WardenNotificationState.isModEnabled()) {
			cir.setReturnValue(currentDarkness);
		}
	}
}
