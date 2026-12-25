# ImageMOTD

[![Java 21](https://img.shields.io/badge/Java-21-green.svg)](https://www.oracle.com/java/technologies/javase-jdk21-downloads.html)
[![Velocity 3.5.1](https://img.shields.io/badge/Velocity-3.5.1-blue.svg)](https://velocitypowered.com/)

[Preview of the MOTD](image.png)

An image based MOTD (Message of the Day) generator for Minecraft server proxies using [Velocity](https://velocitypowered.com/), with an API available as commands for developers.

The plugin reads an image (`plugins/ImageMOTD/images/image.png`), converts it to a coloured text grid (one `█` character per cell, mapped to the closest Minecraft chat colour), and applies it to every server-list ping via `ProxyPingEvent`.

- **Version:** 1.1.0
- **Main class:** `me.nos1qnal.imagemotd.q`
- **API Velocity 3.5.1**
- **Build via Gradle (`build.gradle`) — Java 21**

## Commands

| Command | Description |
| --- | --- |
| `/imagemotd generate` | Generate and cache the MOTD from the provided image |
| `/imagemotd status` | Show the current cached state / image URL / size |
| `/imagemotd reload` | Regenerate the MOTD from the image |

Usage examples:
```
 /imagemotd status
 /imagemotd generate
 /imagemotd reload
```

## Build

The project is built with Gradle on **Java 21**:
```bash
./gradlew build
```
The resulting JAR is in `build/libs/`. Drop it into your Velocity `plugins/` folder.

## Repository

This repository is mirrored at: https://github.com/CyberguySilent/ImageMOTD-Velocity

## Status (v1.1.0)

The `/imagemotd` command is registered and wired to the Velocity lifecycle (`ProxyInitializeEvent` / `ProxyPingEvent` / `ProxyShutdownEvent`). `generate`, `status` and `reload` are fully implemented: the image-to-MOTD rendering runs at startup and on each server-list ping.

## image-maker (optional)

See `image-maker/` — a Bun + `sharp` tool that splits an image into 8×8 tiles, generates MineSkin-compatible 64×64 skin PNGs, uploads them to MineSkin, and writes the skin URLs to a `.txt` file for use with the Paper port (`plugin/` in the original tgb20/ImageMOTD repository).

## License

GPL-3.0 (see LICENSE)

---
Ce projet est développé avec [OpenCode](https://opencode.ai).
