# FallenEden Aeronautics · dev11

Unofficial reconstruction for Minecraft 1.21.1, Fabric and Create LeDok 6.0.11-fabric.25. Includes Simulated, Aeronautics, Offroad and FallenEden compatibility code. [Інструкція українською](BUILD-UA.md).

**Source status.** This repository rebuilds all 1,077 runtime classes without a prebuilt FallenEden mod. The original human-written Fabric project was unavailable. Most executable sources are Java programs that emit JVM instructions with ASM. The 846 reconstructed Java files in [review-java](review-java) are for navigation and review only. Gradle does not compile that directory. This is a low-level reconstruction, not a conventional Fabric Loom checkout. Intermediary names are intentional.

## Build with JDK 21

Use the checked-in Gradle 8.12.1 wrapper. It downloads the pinned Gradle distribution on first use. Only the wrapper binary is tracked. Do not download a separate Gradle plugin or change the JDK major version. The build uses Gradle's ASM 9.7 and JDK 21 internal ASM packages.

| Goal | Linux / macOS | Windows PowerShell |
|---|---|---|
| Compile and run isolated checks without any mod JAR | `./gradlew clean check` | `.\gradlew.bat clean check` |
| Build a local game JAR with assets | `./gradlew clean build` | `.\gradlew.bat clean build` |

For the second command place your own unmodified official **Create Aeronautics 1.3.3** bundle at `local/create-aeronautics-bundled-1.21.1-1.3.3.jar`. The local directory is ignored by Git. The required SHA-256 is `f430c52eedc1a20f7458c9f5b07cc212fe90869bd302c69c6dedf7b75a2a5c9f`. Only the allowlisted resources are read from nested archives. No NeoForge classes are imported. Ukrainian auger wording is applied locally. The old project icon is optional at `local/icon.png`.

Install only `build/libs/FallenEden-Aeronautics-LeDok-dev11-local-uk.jar` on both sides in a test profile. The intermediate code-only archive lacks required resources. Remove any older copy of the mod. Keep a backup of the world. Do not install the NeoForge bundle in the Fabric mods directory.

## Runtime

See [fabric.mod.json](src/main/resources/fabric.mod.json) for the loader constraints. The exact Create and Ponder versions are 6.0.11-fabric.25 and 1.0.69. Other requirements include Fabric Loader ≥0.19.5, Fabric API ≥0.116.19, Sable ≥2.0.6 and <3.0.0, Veil ≥4.3.2, Architectury ≥13.0.0 and Forge Config API Port ≥21.1.6. Flywheel 1.0.6 is recommended. Check bundled dependencies before adding duplicates.

## Editing and verification

- [Logic.java](src/main/java/Logic.java) contains editable dev11 method bodies and compile-time type stand-ins. [Patch.java](src/main/java/Patch.java) binds them to runtime types and applies the compatibility changes. Logic fixtures are excluded from the mod.
- [ASM sources](src/main/java/asm) cover the complete pre-dev11 class set. For a class in `review-java/dev/…/Example.java`, edit `src/main/java/asm/dev/…/ExampleDump.java` or the replacement in Logic.java. Inner classes have separate emitters. Preserve JVM descriptors, stack maps and mixin names. Changes require a rebuild. The reading copy does not update automatically.
- [Assemble.java](src/main/java/Assemble.java) packages the generated classes, service registrations, mixins and data. [Tests](src/test) exercise the logic on fixtures and test the actual transaction bridge with substitute transaction interfaces.
- [Verification notes](VERIFICATION.md) describe the comparison to the original local build. No in-game multiplayer benchmark was run.

## Credits and distribution

Based on The Simulated Team's work and sanufsoii's [unofficial Fabric port, 1.3.2-5](https://www.curseforge.com/minecraft/mc-mods/create-aeronautics-unofficial/files/10363098). See [license notices](licenses) for the MIT code notice, Porting Lib UFO hooks under LGPL-3.0-or-later, and the reserved original assets. The Gradle wrapper has [separate terms](gradle/LICENSE). Original art, sound, and language assets from the bundle are excluded from the repository. Keep local builds private unless permission to redistribute the assets has been established.
