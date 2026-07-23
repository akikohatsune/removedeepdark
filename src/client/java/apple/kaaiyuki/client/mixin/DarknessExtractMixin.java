package apple.kaaiyuki.client.mixin;

import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import net.minecraft.client.renderer.state.LightmapRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Ensures the Darkness effect does not reduce screen brightness
 * by zeroing out the darknessEffectScale in the LightmapRenderState
 * after the extract method populates it.
 */
@Mixin(LightmapRenderStateExtractor.class)
public class DarknessExtractMixin {
	@Inject(method = "extract", at = @At("TAIL"))
	private void neutralizeDarknessInRenderState(LightmapRenderState state, float partialTick, CallbackInfo ci) {
		state.darknessEffectScale = 0.0f;
	}
}
