# AS7 Tech

**AS7 Tech** is a technical progression mod for **Minecraft 1.21.1** built with **NeoForge**.

The goal is to grow from a clean, vanilla-friendly technology foundation into a large industrial ecosystem with energy, machines, logistics, materials, automation, and eventually a mysterious post-game layer called **Stellar progression**.

AS7 Tech is developed by **Gabriel Sousa / gfaraujosousa** and licensed under the **MIT License**.

## Project Identity

- **Mod name:** AS7 Tech
- **Mod ID:** `as7_tech`
- **Minecraft:** `1.21.1`
- **Loader:** NeoForge
- **Language:** Java 21
- **License:** MIT
- **Author:** Gabriel Sousa / gfaraujosousa

## Vision

AS7 Tech is designed as a long-term technical progression mod for public and private modpacks.

The mod starts with practical, understandable systems: basic power generation, energy storage, ore processing, electric smelting, and simple alloys. From there, the design expands toward deeper industrial chains, stronger infrastructure, advanced automation, fluids, gases, upgrades, and high-tier crafting goals.

The guiding idea is simple:

> Start close to vanilla. Grow into industry. End beyond the stars.

## Design Philosophy

AS7 Tech is inspired by the broad feel of modern tech mods, but it is not a clone of any existing project.

The mod aims to be:

- **Modpack-friendly:** balanced around compatibility, tags, configs, and flexible progression.
- **Expandable:** built on clean registries, datagen, machine abstractions, and capability-based automation.
- **Readable:** source code should be approachable for contributors and future maintainers.
- **Industrial without being opaque:** machines should feel powerful, but their early progression should be understandable.
- **Modern sci-fi:** black, purple, and neon green define the visual direction, with placeholder assets during early development.

## Current Alpha Scope

AS7 Tech is currently in early alpha. Version `0.0.1` focuses on the MVP foundation.

Implemented foundation:

- Basic FE generator
- Basic FE energy storage block
- Basic FE energy cable
- Crusher ore processing machine
- Electric furnace
- Alloy smelter
- Custom crusher and alloy recipe types
- Osmium material set
- Osmium ore and deepslate osmium ore
- Common `c:` compatibility tags
- Datagen for models, blockstates, recipes, loot tables, language, tags, and worldgen
- NeoForge capabilities for energy and item automation
- GitHub Actions build workflow

The MVP gameplay loop is:

```text
Energy Generation -> Energy Storage -> Ore Processing -> Electric Smelting -> Alloy Production
```

## Progression Direction

AS7 Tech is planned around several broad tiers.

### Basic / Vanilla Tech

Early progression should feel like vanilla plus technology:

- Simple FE generation
- Basic storage
- Ore doubling
- Electric smelting
- Practical components
- Simple automation hooks

### Industrial

This tier expands the material and machine ecosystem:

- Osmium and other tech materials
- Better cables
- Stronger machines
- Alloys
- Upgrade paths
- More efficient processing

### Advanced

Advanced progression moves into complex infrastructure:

- Fluids
- Gases
- Item logistics
- Higher-tier energy networks
- Side configuration
- Auto-eject behavior
- Mod integration support

### End Game

End-game systems should reward large factories and planning:

- Complex crafting chains
- High-capacity storage
- Powerful machines
- Rare alloys
- Advanced processing lines

### Stellar Post-Game

The Stellar tier is the future identity of AS7 Tech beyond normal end game.

It is planned to include:

- Stellar materials
- Stellar energy systems
- Stellar machines
- Stellar alloys
- Stellar upgrades
- Post-game automation goals
- High-energy crafting chains

The Stellar layer is not part of the first alpha MVP. The current architecture is being prepared so it can be added later without rewriting the whole mod.

## Compatibility Goals

AS7 Tech is intended to play well inside general NeoForge modpacks.

Planned compatibility targets include:

- JEI
- EMI
- Jade
- The One Probe
- Create
- Applied Energistics 2
- Curios
- Mekanism
- Oritech
- Common tech ores, ingots, dusts, plates, rods, gears, fluids, and energy systems

The mod uses NeoForge capabilities and common tags where practical, especially:

- `IEnergyStorage` for FE/RF-style energy
- `IItemHandler` for item automation
- Common `c:` tags such as `c:ingots/osmium`, `c:dusts/osmium`, and `c:ores/osmium`

## Development

Requirements:

- Java 21
- Minecraft 1.21.1
- NeoForge 21.1.x

Useful Gradle tasks:

```powershell
.\gradlew.bat build
.\gradlew.bat runData
.\gradlew.bat runClient
.\gradlew.bat runServer
```

Generated resources live in:

```text
src/generated/resources
```

The project is built around datagen from the beginning so resources stay consistent and reviewable.

## GitHub Actions

The repository includes a GitHub Actions workflow that builds the mod automatically on pushes, pull requests, version tags, and manual runs.

Build artifacts can be downloaded from:

```text
GitHub -> Actions -> Build AS7 Tech -> Artifacts
```

## Contributing

AS7 Tech is intended to be maintainable and friendly to open-source contributions.

Good contributions should:

- Follow the existing package structure.
- Prefer NeoForge 1.21.1 APIs and official documentation.
- Use datagen for generated resources.
- Prefer tags over hardcoded item IDs in recipes.
- Keep client-only code isolated from common/server code.
- Keep changes focused and reviewable.
- Use conventional commits where practical.

## License

AS7 Tech is licensed under the **MIT License**.

You may use it in public modpacks, private modpacks, forks, and open-source projects according to the license terms.
