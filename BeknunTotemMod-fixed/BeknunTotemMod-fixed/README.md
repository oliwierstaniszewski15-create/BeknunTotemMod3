# BeknunOffhand

Client-side Fabric mod for Minecraft 1.21.11.

## Controls

Open the normal player inventory with `E`, then press `C`. The mod finds the first Totem of Undying in the player's inventory and swaps it with the offhand item (for example, a shield). The key can be changed in Options → Controls → Key Binds.

## Build

Requires Java 21 and Gradle 9.2.1 or compatible. Run:

```bash
gradle --no-daemon clean build
```

The compiled mod is generated in `build/libs/`.
