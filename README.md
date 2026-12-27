# Sign Swap Fix

Client-side Fabric mod for Minecraft Java 1.21.4.

While editing a normal or hanging sign, the configured **Swap Item With Offhand** key (F by default) sends Minecraft's native `SWAP_ITEM_WITH_OFFHAND` player-action packet. The key is consumed by the sign screen instead of being inserted into the text.

## Features
- Swaps the selected hotbar item with the offhand item.
- Suppresses the configured swap key as sign text.
- Uses the key binding configured in Minecraft controls.
- Client-side only; no server-side mod is required.

## Requirements
- Minecraft Java 1.21.4
- Fabric Loader 0.16.9 or newer
- Java 21

Fabric API is not required.

## Build
Run from the repository root:

```sh
gradle build
```

The mod JAR is created at `build/libs/signswapfix-1.0.4.jar`.

On Windows, run `build.bat`. On Linux/macOS, run `./build.sh`.

## Install
Copy `signswapfix-1.0.4.jar` into `.minecraft/mods` and launch Minecraft 1.21.4 with Fabric.
