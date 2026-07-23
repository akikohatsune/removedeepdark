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
import net.minecraft.client.renderer.fog.environment.DarknessFogEnvironment;
import net.minecraft.client.renderer.fog.environment.MobEffectFogEnvironment;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.material.FogType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Ensures MobEffectFogEnvironment reports DarknessFogEnvironment as not applicable.
 */
@Mixin(value = MobEffectFogEnvironment.class, remap = true)
public class MobEffectFogMixin {
	@Inject(method = "isApplicable", at = @At("HEAD"), cancellable = true, require = 0)
	private void disableDarknessFogApplicable(FogType fogType, Entity entity, CallbackInfoReturnable<Boolean> cir) {
		if (WardenNotificationState.isModEnabled() && (Object) this instanceof DarknessFogEnvironment) {
			cir.setReturnValue(false);
		}
	}
}
