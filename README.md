# RemoveDeepDark

RemoveDeepDark is a client-side Fabric mod for Minecraft versions 1.19+ up to 26.1+. It completely eliminates all screen dimming, darkness fog, and pulsation effects caused by the Darkness mob effect (Warden / Deep Dark).

---

## Commands

| Command | Description |
| --- | --- |
| `/rdn main off` | Disable RemoveDeepDark feature (restore vanilla darkness & fog) |
| `/rdn main on` | Enable RemoveDeepDark feature (remove darkness & fog) |
| `/rdn mess off` | Disable chat notifications when Warden emerges |
| `/rdn mess on` | Enable chat notifications |
| `/rdn ver` | Check mod version and environment details |
| `/rdn` | View feature status and command help |

---

## Compatibility & Dependencies

- **Zero Fabric API Dependency**: Runs completely **standalone** on Fabric Loader alone. Does **NOT** require Fabric API (`fabric-api`).
- **Minecraft**: Compatible with **Minecraft 26.1+** (Mojang Mappings).
- **Environment**: Client-side only. Safe to use on vanilla and modded multiplayer servers.
- **Mod Loader**: Fabric Loader >= 0.14.0.

---

## Building from Source

Requires JDK 25+ for MC 26.1 development environment.

1. Clone the repository:
   ```bash
   git clone https://github.com/akikohatsune/removedeepdark.git
   cd removedeepdark-26.1
   ```

2. Run the build script:
   - On Windows: Double-click `build.bat` or run `.\gradlew.bat build` in Terminal.
   - On Linux/macOS: `./gradlew build`

3. The compiled JAR artifact will be created at: `build/libs/removedeepdark-1.0.0.jar`

---

## License

This project is completely open source. Feel free to inspect, contribute, or use code snippets in your own projects.

- **License**: MIT
