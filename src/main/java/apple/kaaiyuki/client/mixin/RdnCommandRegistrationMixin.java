package apple.kaaiyuki.client.mixin;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public class RdnCommandRegistrationMixin {

    @Shadow
    private CommandDispatcher<ClientSuggestionProvider> commands;

    @Inject(method = "handleCommands", at = @At("RETURN"))
    private void registerRdnCommand(ClientboundCommandsPacket packet, CallbackInfo ci) {
        com.mojang.brigadier.Command<ClientSuggestionProvider> dummy = context -> 0;

        LiteralArgumentBuilder<ClientSuggestionProvider> rdnNode = LiteralArgumentBuilder.<ClientSuggestionProvider>literal("rdn")
            .executes(dummy)
            .then(LiteralArgumentBuilder.<ClientSuggestionProvider>literal("main")
                .then(LiteralArgumentBuilder.<ClientSuggestionProvider>literal("on").executes(dummy))
                .then(LiteralArgumentBuilder.<ClientSuggestionProvider>literal("off").executes(dummy)))
            .then(LiteralArgumentBuilder.<ClientSuggestionProvider>literal("mess")
                .then(LiteralArgumentBuilder.<ClientSuggestionProvider>literal("on").executes(dummy))
                .then(LiteralArgumentBuilder.<ClientSuggestionProvider>literal("off").executes(dummy)))
            .then(LiteralArgumentBuilder.<ClientSuggestionProvider>literal("msg")
                .then(LiteralArgumentBuilder.<ClientSuggestionProvider>literal("on").executes(dummy))
                .then(LiteralArgumentBuilder.<ClientSuggestionProvider>literal("off").executes(dummy)))
            .then(LiteralArgumentBuilder.<ClientSuggestionProvider>literal("ver").executes(dummy))
            .then(LiteralArgumentBuilder.<ClientSuggestionProvider>literal("version").executes(dummy));

        // Register it in the client-side command dispatcher to fix red syntax highlighting and enable auto-complete
        this.commands.getRoot().addChild(rdnNode.build());
    }
}
