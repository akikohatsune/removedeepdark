/*
 * ==============================================================================
 * RemoveDeepDark
 * Note: This code is un-obfuscated (open source). You can view, contribute,
 * or fetch the full source code on GitHub:
 * https://github.com/akikohatsune/removedeepdark
 * ==============================================================================
 */

package apple.kaaiyuki.client.mixin;

import net.minecraft.client.renderer.fog.environment.DarknessFogEnvironment;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.material.FogType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Prevents Darkness fog activation in MC 26.1+.
 * Uses require = 0 for backwards compatibility with older MC versions.
 */
@Mixin(DarknessFogEnvironment.class)
public class DarknessFogMixin {
	@Inject(method = "isApplicable", at = @At("HEAD"), cancellable = true, require = 0)
	private void disableDarknessFog(FogType fogType, Entity entity, CallbackInfoReturnable<Boolean> cir) {
		cir.setReturnValue(false);
	}

	@Inject(method = "getModifiedDarkness", at = @At("HEAD"), cancellable = true, require = 0)
	private void preventDarknessModification(LivingEntity entity, float currentDarkness, float partialTick, CallbackInfoReturnable<Float> cir) {
		cir.setReturnValue(currentDarkness);
	}
}
