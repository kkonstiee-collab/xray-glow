# Chunk Ore Glow

**Minecraft 1.20.1 Fabric mod**

Makes all ores in the **chunk you are currently standing in** glow with colored outlines (similar to the vanilla Glowing effect).

Also plays a satisfying sound when you mine ores.

## Features

- **Ore Glow**: Outlines every ore block in your current chunk with color-coded lines.
  - Diamond / Deepslate Diamond → Cyan
  - Emerald → Green
  - Gold → Gold
  - Iron → Silver/White
  - Redstone → Red
  - Lapis → Blue
  - Copper → Orange
  - Ancient Debris → Brown
  - Coal / Quartz → Gray/White
- **Toggle Glow**: Press **G** (changeable)
- **Satisfying Mining Sound**: Experience-orb style chime when mining any ore (extra chime for diamonds & ancient debris)
- **Toggle Sound**: Press **H** (changeable)
- **In-game Menu**: Press **O** to open a simple settings screen where you can toggle both features
- All keybinds are fully changeable in **Options → Controls → Key Binds → Chunk Ore Glow**
- Settings are saved automatically to `config/chunkoreglow.json`

## Installation

1. Install **Fabric Loader** for Minecraft 1.20.1
2. Install **Fabric API**
3. Build this mod (see below) or place the compiled `.jar` into your `mods` folder
4. Launch the game

## Easiest way: Build on GitHub (recommended)

1. Create a new repository on GitHub (public or private).
2. Upload / push this whole project to the repository.
3. Go to the **Actions** tab of your repository.
4. You will see a workflow called **Build Mod**. Click it and then click **Run workflow** (or just push any change).
5. Wait 1–2 minutes for it to finish.
6. When it succeeds, open the completed run → scroll down to **Artifacts**.
7. Download **ChunkOreGlow-1.20.1**.
8. Inside the zip you will find `chunkoreglow-1.0.0.jar` — put that in your Minecraft `mods` folder (together with Fabric API).

You can also trigger the build manually any time from the Actions tab.

## Building locally

Requirements:
- Java 17 or newer
- Internet connection (first build downloads Minecraft + mappings)

```bash
cd ChunkOreGlow
bash gradlew build
```

The finished jar will be in:
`build/libs/chunkoreglow-1.0.0.jar`

## How to use

- Walk into a chunk that has ores → they will be outlined if Glow is ON
- Press **G** to toggle the glow on/off
- Press **H** to toggle the mining sound on/off
- Press **O** to open the settings menu
- Mine an ore while sound is enabled → satisfying chime plays

## Notes

- Client-side only. Works on any multiplayer server.
- Only scans the single chunk you are in (very lightweight).
- The outline is drawn with lines (looks very close to the glowing effect). For a true post-process outline you would need more advanced rendering.

Enjoy!
