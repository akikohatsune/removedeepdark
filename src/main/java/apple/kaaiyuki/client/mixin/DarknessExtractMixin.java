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
import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import net.minecraft.client.renderer.state.LightmapRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Neutralizes darkness in LightmapRenderState in MC 26.1+.
 * Uses require = 0 for backwards compatibility with older MC versions.
 */
@Mixin(LightmapRenderStateExtractor.class)
public class DarknessExtractMixin {
	@Inject(method = "extract", at = @At("TAIL"), require = 0)
	private void neutralizeDarknessInRenderState(LightmapRenderState state, float partialTick, CallbackInfo ci) {
		if (WardenNotificationState.isModEnabled()) {
			state.darknessEffectScale = 0.0f;
		}
	}
}
