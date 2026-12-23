A [BlueMap](https://modrinth.com/plugin/bluemap) addon that shows the structures and biomes of your Minecraft world on the map, each kind as its own layer: villages, ocean monuments, woodland mansions, trial chambers, end city ships, lush caves and the rest.

It reads the region files of your world. It does not calculate anything from the seed. Seed-based tools are wrong in old worlds, where chunks near spawn come from older Minecraft versions and pruned areas were generated again. This addon shows what is really there.

## What you get

- One toggleable layer per structure type and per biome. Every layer starts switched off, and the config chooses which ones start on.
- A popup on each structure marker with its name and block coordinates.
- Icons made from the vanilla textures.
- Incremental scans: the first scan reads every chunk, later scans read only new and changed chunks. A scan runs when BlueMap starts or reloads, not while the server runs.
- Chunks from Minecraft 1.13 to 26.4. Chunks saved before 1.13 are counted, not read.
- Read-only access to the world. It takes no locks, so the server can keep running.

## Requirements

- BlueMap 5.29 or newer
- Java 25

## Install

| Server | Put the jar in |
|---|---|
| Fabric, NeoForge | `mods/` |
| Paper | `plugins/` |
| Forge | `config/bluemap/packs/` |
| BlueMap CLI | `config/packs/` |

The jar also works from BlueMap's `packs` folder on Fabric, NeoForge and Paper. Put it in one place only, then restart the server or the CLI. To update, replace the jar, and never keep two versions.

If two BlueMap instances share one map storage, for example a plugin and a CLI container, only one of them may scan. Before you add the jar to the other one, create `bluemap-worldscan/config.json` in its BlueMap config folder (`config/bluemap/`, `plugins/BlueMap/` or `config/`) with `{ "scan": false }`.

## Before you install

- **The first scan of a large world takes hours.** It is limited to 500 chunks per second by default, so 4.2 million chunks take about 2.3 hours. The layers appear when the scan is complete.
- **Everyone who can open your map can see the layers**, including structure positions and the outline of the generated world. To keep something off the map, do not build it: `structures.disabledLayers`, `biomes.disabled` or `"enabled": false` under `biomes`. A layer that only starts switched off is still visible to everyone.
- **The browser loads every built layer**, also the switched-off ones. On a large world, use the same settings to build fewer. Mineshafts and buried treasure are not built by default.
- **It connects to Mojang.** The scanning instance reads the version list from mojang.com after its first completed scan in each run, and downloads the newest Minecraft client jar when it does not have it, to make the icons and biome names. It sends no data about your world or server.

The full list of settings, layer ids and biome ids is in the [README](https://github.com/MekBits/bluemap-worldscan#readme).

## Credits

MIT licensed. The layer names, zoom levels, popup and icon method are adapted from [bluemap-structures-paper](https://github.com/a24k/bluemap-structures-paper) by a24k (MIT). Not affiliated with BlueMap, Mojang or Microsoft.
