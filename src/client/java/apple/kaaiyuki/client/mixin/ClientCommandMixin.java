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
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Intercepts client commands starting with "rdn" to support commands like:
 * /rdn mess off
 * /rdn mess on
 * /rdn ver
 */
@Mixin(ClientPacketListener.class)
public class ClientCommandMixin {
	@Inject(method = "sendCommand", at = @At("HEAD"), cancellable = true)
	private void onSendCommand(String command, CallbackInfo ci) {
		if (command == null) return;
		String cmd = command.trim().toLowerCase();

		if (cmd.startsWith("rdn")) {
			if (cmd.equalsIgnoreCase("rdn ver") || cmd.equalsIgnoreCase("rdn version")) {
				sendChat("[rdn] RemoveDeepDark v1.0.0 (MC 26.1 - Fabric Client)");
				ci.cancel();
			} else if (cmd.equalsIgnoreCase("rdn mess off") || cmd.equalsIgnoreCase("rdn msg off")) {
				WardenNotificationMixin.setMessageEnabled(false);
				sendChat("[rdn] Warden chat notifications turned OFF.");
				ci.cancel();
			} else if (cmd.equalsIgnoreCase("rdn mess on") || cmd.equalsIgnoreCase("rdn msg on")) {
				WardenNotificationMixin.setMessageEnabled(true);
				sendChat("[rdn] Warden chat notifications turned ON.");
				ci.cancel();
			} else if (cmd.startsWith("rdn mess") || cmd.startsWith("rdn msg") || cmd.equalsIgnoreCase("rdn")) {
				boolean current = WardenNotificationMixin.isMessageEnabled();
				sendChat("[rdn] RemoveDeepDark v1.0.0 | Notifications: " + (current ? "ON" : "OFF") + " | Commands: /rdn mess <on|off>, /rdn ver");
				ci.cancel();
			}
		}
	}

	@Unique
	private static void sendChat(String msg) {
		Minecraft client = Minecraft.getInstance();
		if (client.gui != null && client.gui.getChat() != null) {
			client.gui.getChat().addClientSystemMessage(Component.literal(msg));
		}
	}
}
