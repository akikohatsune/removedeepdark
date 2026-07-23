package apple.kaaiyuki.client.mixin;

import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Neutralizes the Darkness mob effect's impact on the lightmap.
 * Forces calculateDarknessScale to return 0, removing the pulsating
 * screen dimming effect entirely.
 */
@Mixin(LightmapRenderStateExtractor.class)
public class DarknessLightmapMixin {
	@Inject(method = "calculateDarknessScale", at = @At("HEAD"), cancellable = true)
	private void removeDarknessScale(LivingEntity entity, float darknessEffect, float partialTick, CallbackInfoReturnable<Float> cir) {
		cir.setReturnValue(0.0f);
	}
}
