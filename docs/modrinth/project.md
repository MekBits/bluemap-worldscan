# Modrinth listing

The values for the project form. [description.md](description.md) is the project description and
[version-1.3.0.md](version-1.3.0.md) the version changelog.

## Project

| Field | Value |
|---|---|
| Name | BlueMap World Scan |
| Slug | `bluemap-worldscan` |
| Summary | Shows the structures and biomes stored in your world's chunks as BlueMap layers, so old and pruned areas are right too. |
| Categories | Utility, Management |
| Environment | Server only |
| License | MIT |
| Source | https://github.com/MekBits/bluemap-worldscan |
| Issues | https://github.com/MekBits/bluemap-worldscan/issues |
| Wiki | https://github.com/MekBits/bluemap-worldscan#readme |

## Version 1.3.0

| Field | Value |
|---|---|
| Version number | `1.3.0` |
| Title | BlueMap World Scan 1.3.0 |
| Release channel | Release |
| File | `bluemap-worldscan-1.3.0.jar` from the GitHub release `v1.3.0` |
| Game versions | 26.1, 26.1.1, 26.1.2, 26.2, 26.3 |
| Loaders | Fabric, NeoForge, Paper |
| Dependencies | [BlueMap](https://modrinth.com/plugin/bluemap), required |

26.4 is left out: the addon has not been run against a 26.4 world, and it has no colour of its own
for the new Ice Caves biome.

## Loaders

The jar was run as a Fabric mod, a NeoForge mod and a Paper plugin on Minecraft 26.3 with BlueMap
5.29.

- Do not tick Forge. Modrinth would accept the jar, but on Forge it works only from BlueMap's
  `packs` folder.
- Spigot and Folia are left out: the jar has not been run on them.

## Disclosures

Modrinth's [content rules](https://modrinth.com/legal/rules), section 6:

- Apply "Contains AI-generated content" when a substantial part of the code, or any text on the
  project page, comes from generative AI.
- A project that is mostly generative AI output cannot be published publicly. It can be unlisted.
- The icon and gallery images must not be generated or edited with AI.

Settle the disclosures and whether the project is listed or unlisted before publishing.

## Icon

A square image, 512x512, that stays readable at 64x64. Draw it by hand or compose it from your own
screenshot. Do not use Mojang textures or the BlueMap logo.

Ideas:

1. A flat map tile with one large marker pin on it.
2. A chunk grid seen from above, a few cells filled in different biome colours, one marker.
3. A magnifying glass over a grid of chunks.

## Gallery

Screenshots of a real map, with no player markers, player names or bases in view:

1. A map with several structure layers switched on.
2. A map with a few biome layers switched on.
3. A marker popup with name and coordinates.
4. The layer list in the sidebar.
