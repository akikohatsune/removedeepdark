/*
 * ==============================================================================
 * RemoveDeepDark
 * Note: This code is un-obfuscated (open source). You can view, contribute,
 * or fetch the full source code on GitHub:
 * https://github.com/akikohatsune/removedeepdark
 * ==============================================================================
 */

package apple.kaaiyuki.client.util;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;

public class RdnTextUtil {
	private static final TextColor R_COLOR = TextColor.fromRgb(0xF45464);
	private static final TextColor D_COLOR = TextColor.fromRgb(0xC42AA6);
	private static final TextColor N_COLOR = TextColor.fromRgb(0x9400E8);
	private static final TextColor BRACKET_COLOR = TextColor.fromRgb(0x888888);

	public static MutableComponent getPrefix() {
		return Component.literal("[")
			.setStyle(Style.EMPTY.withColor(BRACKET_COLOR))
			.append(Component.literal("r").setStyle(Style.EMPTY.withColor(R_COLOR)))
			.append(Component.literal("d").setStyle(Style.EMPTY.withColor(D_COLOR)))
			.append(Component.literal("n").setStyle(Style.EMPTY.withColor(N_COLOR)))
			.append(Component.literal("] ").setStyle(Style.EMPTY.withColor(BRACKET_COLOR)));
	}

	public static Component createMessage(String text) {
		return getPrefix().append(Component.literal(text));
	}
}
