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
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Intercepts and registers client commands starting with "rdn" to support commands like:
 * /rdn main off
 * /rdn main on
 * /rdn mess off
 * /rdn mess on
 * /rdn ver
 */
@Mixin(ClientPacketListener.class)
public class ClientCommandMixin {
	@Shadow
	private CommandDispatcher<SharedSuggestionProvider> commands;

	@Inject(method = "handleCommands", at = @At("RETURN"))
	private void registerClientCommands(ClientboundCommandsPacket packet, CallbackInfo ci) {
		if (this.commands == null) return;

		this.commands.register(
			LiteralArgumentBuilder.<SharedSuggestionProvider>literal("rdn")
				.executes(context -> 1)
				.then(LiteralArgumentBuilder.<SharedSuggestionProvider>literal("main")
					.then(LiteralArgumentBuilder.<SharedSuggestionProvider>literal("on").executes(context -> 1))
					.then(LiteralArgumentBuilder.<SharedSuggestionProvider>literal("off").executes(context -> 1))
				)
				.then(LiteralArgumentBuilder.<SharedSuggestionProvider>literal("mess")
					.then(LiteralArgumentBuilder.<SharedSuggestionProvider>literal("on").executes(context -> 1))
					.then(LiteralArgumentBuilder.<SharedSuggestionProvider>literal("off").executes(context -> 1))
				)
				.then(LiteralArgumentBuilder.<SharedSuggestionProvider>literal("msg")
					.then(LiteralArgumentBuilder.<SharedSuggestionProvider>literal("on").executes(context -> 1))
					.then(LiteralArgumentBuilder.<SharedSuggestionProvider>literal("off").executes(context -> 1))
				)
				.then(LiteralArgumentBuilder.<SharedSuggestionProvider>literal("ver").executes(context -> 1))
				.then(LiteralArgumentBuilder.<SharedSuggestionProvider>literal("version").executes(context -> 1))
		);
	}

	@Inject(method = "sendCommand", at = @At("HEAD"), cancellable = true)
	private void onSendCommand(String command, CallbackInfo ci) {
		if (command == null) return;
		String cmd = command.trim().toLowerCase();

		if (cmd.startsWith("rdn")) {
			if (cmd.equalsIgnoreCase("rdn ver") || cmd.equalsIgnoreCase("rdn version")) {
				sendChat("RemoveDeepDark v1.0.0 (MC 26.1 - Fabric Client)");
				ci.cancel();
			} else if (cmd.equalsIgnoreCase("rdn main off")) {
				WardenNotificationState.setModEnabled(false);
				sendChat("RemoveDeepDark feature turned OFF.");
				ci.cancel();
			} else if (cmd.equalsIgnoreCase("rdn main on")) {
				WardenNotificationState.setModEnabled(true);
				sendChat("RemoveDeepDark feature turned ON.");
				ci.cancel();
			} else if (cmd.equalsIgnoreCase("rdn mess off") || cmd.equalsIgnoreCase("rdn msg off")) {
				WardenNotificationState.setMessageEnabled(false);
				sendChat("Warden chat notifications turned OFF.");
				ci.cancel();
			} else if (cmd.equalsIgnoreCase("rdn mess on") || cmd.equalsIgnoreCase("rdn msg on")) {
				WardenNotificationState.setMessageEnabled(true);
				sendChat("Warden chat notifications turned ON.");
				ci.cancel();
			} else if (cmd.startsWith("rdn")) {
				boolean mainState = WardenNotificationState.isModEnabled();
				boolean msgState = WardenNotificationState.isMessageEnabled();
				sendChat("RemoveDeepDark v1.0.0 | Main: " + (mainState ? "ON" : "OFF") + " | Messages: " + (msgState ? "ON" : "OFF") + " | Commands: /rdn main <on|off>, /rdn mess <on|off>, /rdn ver");
				ci.cancel();
			}
		}
	}

	@Unique
	private static void sendChat(String msg) {
		Minecraft client = Minecraft.getInstance();
		if (client.gui != null && client.gui.getChat() != null) {
			client.gui.getChat().addClientSystemMessage(RdnTextUtil.createMessage(msg));
		}
	}
}
