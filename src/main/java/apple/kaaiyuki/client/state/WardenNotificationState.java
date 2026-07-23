/*
 * ==============================================================================
 * RemoveDeepDark
 * Note: This code is un-obfuscated (open source). You can view, contribute,
 * or fetch the full source code on GitHub:
 * https://github.com/akikohatsune/removedeepdark
 * ==============================================================================
 */

package apple.kaaiyuki.client.state;

public class WardenNotificationState {
	private static boolean modEnabled = true;
	private static boolean messageEnabled = true;

	public static boolean isModEnabled() {
		return modEnabled;
	}

	public static void setModEnabled(boolean enabled) {
		modEnabled = enabled;
	}

	public static boolean isMessageEnabled() {
		return messageEnabled;
	}

	public static void setMessageEnabled(boolean enabled) {
		messageEnabled = enabled;
	}
}
