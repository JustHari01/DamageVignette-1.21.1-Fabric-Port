# DamageVignette (UNOFFICIAL) for Fabric 1.21.1

This compatibility port brings Octol1ttle's DamageVignette 3.0.0 to Minecraft Java 1.21.1 on Fabric. It displays a red vignette as the player's health decreases. The port is unofficial and has no affiliation with the original author.

## Requirements

- Minecraft Java 1.21.1
- Fabric Loader 0.16.14 or newer
- Fabric API for Minecraft 1.21.1
- Java 21

Install the JAR in the client `mods` folder. The port preserves the upstream health vignette and texture. The unused air and hunger vignette classes remain unregistered as in the upstream version.

## Credits and license

- [Original project by Octol1ttle](https://modrinth.com/mod/damagevignette)
- [Original source and MIT license](https://github.com/Octol1ttle/DamageVignette/tree/3.0.0)
- [Source for this unofficial port](https://github.com/JustHari01/DamageVignette-1.21.1-Fabric-Port)

The original copyright and MIT license are included in `LICENSE`.

## Build

Run `./gradlew build` using Java 21. The remapped JAR is in `build/libs`.

AI tools assisted with the compatibility changes and documentation.
