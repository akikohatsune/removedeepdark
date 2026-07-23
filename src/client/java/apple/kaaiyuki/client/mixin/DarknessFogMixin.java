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
 * Prevents the Darkness mob effect from creating fog.
 * Makes DarknessFogEnvironment report as never applicable and
 * prevents it from modifying the darkness level.
 */
@Mixin(DarknessFogEnvironment.class)
public class DarknessFogMixin {
	/**
	 * Forces isApplicable to return false, preventing Darkness fog from ever activating.
	 */
	@Inject(method = "isApplicable", at = @At("HEAD"), cancellable = true)
	private void disableDarknessFog(FogType fogType, Entity entity, CallbackInfoReturnable<Boolean> cir) {
		cir.setReturnValue(false);
	}

	/**
	 * Prevents Darkness from modifying the darkness multiplier.
	 * Returns the existing darkness value unchanged (no additional darkening).
	 */
	@Inject(method = "getModifiedDarkness", at = @At("HEAD"), cancellable = true)
	private void preventDarknessModification(LivingEntity entity, float currentDarkness, float partialTick, CallbackInfoReturnable<Float> cir) {
		cir.setReturnValue(currentDarkness);
	}
}
