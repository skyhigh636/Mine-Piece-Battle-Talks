# MinePiece Attack Announcer

Forge addon for Minecraft 1.20.1 that announces named MinePiece attacks in chat.

## Requirements

- Java 17
- The MinePiece mod and its required dependencies installed in a Minecraft 1.20.1 Forge instance
- Bash, `unzip`, and `awk` to run the dependency setup script

The MinePiece and dependency jars are not included in this repository. The build
uses the local jars from your installed `mods` directory.

## Build

From the repository root, link the installed mods into the local development
library directory:

```sh
./setup-dev-run.sh /path/to/minecraft/mods
```

Alternatively, set `MINEPIECE_MODS_DIR` to that directory. Then build and launch
the development client with:

```sh
./gradlew build
./gradlew runClient
```

The setup script requires MinePiece, GeckoLib, Kleider's Custom Renderer, and
Player Animator jars in the supplied directory. The generated `libs/`, Gradle
cache, build output, and game run directory are local-only and ignored by Git.

## Install

After building, copy the remapped jar from `build/libs/` (without the
`-unobfuscated` suffix) into the `mods` directory of a Minecraft 1.20.1 Forge
installation that also has MinePiece and its dependencies installed.
