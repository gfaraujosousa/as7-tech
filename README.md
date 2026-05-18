
# AS7 Tech

AS7 Tech is a NeoForge 1.21.1 technical progression mod by Gabriel Sousa / gfaraujosousa.

The current MVP foundation introduces a clean FE-powered industrial loop:

- Basic FE generation
- Basic FE storage
- Basic FE cable transfer
- Crusher ore processing
- Electric smelting
- Alloy processing
- Osmium materials and ore generation
- Datagen-driven models, tags, recipes, loot tables, language, and worldgen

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

Generated resources live in `src/generated/resources` and are included by Gradle.

## License

AS7 Tech is licensed under the MIT License.
