/*
 * ==============================================================================
 * RemoveDeepDark
 * Note: This code is un-obfuscated (open source). You can view, contribute,
 * or fetch the full source code on GitHub:
 * https://github.com/akikohatsune/removedeepdark
 * ==============================================================================
 */

package apple.kaaiyuki.client.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Sends a single chat notification when a Warden is summoned or nearby,
 * with a toggleable state controlled via /rdn mess on/off.
 */
@Mixin(SoundManager.class)
public class WardenNotificationMixin {
	@Unique
	private static boolean messageEnabled = true;
	@Unique
	private static long lastNotificationTime = 0;
	@Unique
	private static final long COOLDOWN_MS = 15000; // 15 seconds cooldown

	public static void setMessageEnabled(boolean enabled) {
		messageEnabled = enabled;
	}

	public static boolean isMessageEnabled() {
		return messageEnabled;
	}

	@Inject(method = "play", at = @At("HEAD"))
	private void onPlaySound(SoundInstance sound, CallbackInfoReturnable<?> cir) {
		if (!messageEnabled || sound == null) return;

		Identifier id = sound.getIdentifier();
		if (id == null) return;

		String path = id.getPath();
		if (path.contains("sculk_shrieker.shriek") || path.contains("warden.emerge") || path.contains("warden.dig")) {
			long now = System.currentTimeMillis();
			if (now - lastNotificationTime > COOLDOWN_MS) {
				lastNotificationTime = now;
				Minecraft client = Minecraft.getInstance();
				if (client.player != null && client.gui != null && client.gui.getChat() != null) {
					client.gui.getChat().addClientSystemMessage(
						Component.literal("[rdn] Something emerges from the Deep Dark...")
					);
				}
			}
		}
	}
}
