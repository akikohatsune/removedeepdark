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
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Fallback target for Minecraft 1.19 - 1.20 where LightmapTextureManager was used.
 * Uses require = 0 so it skips silently on MC 26.1+ where LightmapTextureManager is refactored.
 */
@Mixin(targets = "net.minecraft.client.renderer.LightmapTextureManager", remap = true)
public class LegacyDarknessLightmapMixin {
	@Inject(method = "getDarknessFactor", at = @At("HEAD"), cancellable = true, require = 0)
	private void removeDarknessFactor(float partialTick, CallbackInfoReturnable<Float> cir) {
		if (WardenNotificationState.isModEnabled()) {
			cir.setReturnValue(0.0f);
		}
	}
}
