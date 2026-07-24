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
import apple.kaaiyuki.client.util.RdnTextUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Intercepts chat input at the ChatScreen level — the earliest point before
 * any Brigadier parsing or server packet is created.
 * This ensures /rdn commands never reach the server on ANY Minecraft version.
 */
@Mixin(ChatScreen.class)
public class ChatCommandMixin {
	@Inject(method = "handleChatInput", at = @At("HEAD"), cancellable = true)
	private void interceptRdnCommand(String text, boolean addToHistory, CallbackInfo ci) {
		if (text == null) return;
		String trimmed = text.trim();

		// Only intercept /rdn commands
		if (!trimmed.toLowerCase().startsWith("/rdn")) return;

		// Strip the leading slash to get the raw command
		String cmd = trimmed.substring(1).trim().toLowerCase();

		if (cmd.equalsIgnoreCase("rdn ver") || cmd.equalsIgnoreCase("rdn version")) {
			sendChat("RemoveDeepDark v1.0.0 (MC 26.1+ - Fabric Client)");
		} else if (cmd.equalsIgnoreCase("rdn main off")) {
			WardenNotificationState.setModEnabled(false);
			sendChat("RemoveDeepDark feature turned OFF.");
		} else if (cmd.equalsIgnoreCase("rdn main on")) {
			WardenNotificationState.setModEnabled(true);
			sendChat("RemoveDeepDark feature turned ON.");
		} else if (cmd.equalsIgnoreCase("rdn mess off") || cmd.equalsIgnoreCase("rdn msg off")) {
			WardenNotificationState.setMessageEnabled(false);
			sendChat("Warden chat notifications turned OFF.");
		} else if (cmd.equalsIgnoreCase("rdn mess on") || cmd.equalsIgnoreCase("rdn msg on")) {
			WardenNotificationState.setMessageEnabled(true);
			sendChat("Warden chat notifications turned ON.");
		} else {
			boolean mainState = WardenNotificationState.isModEnabled();
			boolean msgState = WardenNotificationState.isMessageEnabled();
			sendChat("RemoveDeepDark v1.0.0 | Notifications: " + (mainState ? "ON" : "OFF") + " | Messages: " + (msgState ? "ON" : "OFF") + " | Commands:");
			sendChat("  /rdn mess <on|off>, /rdn ver");
		}

		// Close the chat screen after handling
		Minecraft.getInstance().setScreenAndShow(null);

		// Return true and cancel — prevents any further processing
		ci.cancel();
	}

	@Unique
	private static void sendChat(String msg) {
		Minecraft client = Minecraft.getInstance();
		if (client.player != null) {
			client.player.sendSystemMessage(RdnTextUtil.createMessage(msg));
		}
	}
}
