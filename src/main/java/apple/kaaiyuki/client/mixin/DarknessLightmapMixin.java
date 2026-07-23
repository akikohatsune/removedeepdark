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
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Neutralizes the Darkness mob effect's impact on the lightmap in MC 26.1+.
 * Uses require = 0 for backwards compatibility with older MC versions.
 */
@Mixin(LightmapRenderStateExtractor.class)
public class DarknessLightmapMixin {
	@Inject(method = "calculateDarknessScale", at = @At("HEAD"), cancellable = true, require = 0)
	private void removeDarknessScale(LivingEntity entity, float darknessEffect, float partialTick, CallbackInfoReturnable<Float> cir) {
		if (WardenNotificationState.isModEnabled()) {
			cir.setReturnValue(0.0f);
		}
	}
}
