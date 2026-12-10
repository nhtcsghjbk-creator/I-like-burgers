# More Motion — Beta 0.1

A client-side first-person animation mod for Minecraft Java 1.21.11 on Fabric.

## Beta 0.1 changes
- Preserves the charcoal/dark-blue interface with the original lime accent.
- Adds a hand editor with six live offset/rotation sliders. Neutral is 50; changes save in `config/snapshift.properties`.
- Adds a faster, stylized strike curve for vanilla pickaxes, axes, hoes, and shovels, alongside the existing Jab, Cleave, and Hook presets.
- Registers **Open More Motion Studio** in **Options → Controls → Key Binds** (default **J**; the key is rebindable).
- Adds a compact mod icon and labels the UI/version Beta 0.1.

## Build
Requires JDK 21 and Gradle. Run `gradle build` from this directory. The build uses Fabric Loom 1.13.6, Minecraft 1.21.11, Yarn 1.21.11+build.6, Fabric Loader 0.19.3, and Fabric API `0.141.7+1.21.11`.

The resulting mod JAR is written to `build/libs/`. Install it with Fabric Loader and Fabric API in the 1.21.11 client `mods` folder. It is client-side only; avoid running two first-person animation mods at once.

## Validation note
This source package was statically checked for resource/JSON consistency. It was not compiled or run in-game in the authoring environment, so please build and test before distributing it.
