<img src="logo.png" width="128" alt="JRFTL logo">

# Just Another Rotten Flesh to Leather Mod for Fabric

[![Minecraft Java Edition 26.1](https://img.shields.io/badge/Minecraft_Java-26.1-3C8527)](#usage)
[![Fabric Loader](https://img.shields.io/badge/Loader-Fabric-DBD0B4)](#usage)
[![Java 25](https://img.shields.io/badge/Java-25-E76F00)](#usage)
[![Build from source](https://img.shields.io/badge/Build-from_source-6F42C1)](#build-from-source)

JRFTL lets you turn rotten flesh into leather in a furnace or smoker. A smoker
cooks it twice as fast. Optional Hard Mode adds a crafting step before cooking.

This fork brings JRFTL 1.10.0 to **Minecraft Java Edition 26.1** on Fabric.

![Smelting rotten flesh into leather in a furnace](easy_mode_smelting.gif)

## Usage

1. Install [Fabric Loader](https://fabricmc.net/use/installer/) 0.20.1 or newer
   for Minecraft 26.1 and run the game with Java 25.
2. [Build the mod JAR from source](#build-from-source). Copy it into your
   instance's `mods` folder along with Fabric API.
3. For multiplayer, install the mod and Fabric API on both the client and the
   dedicated server.

| Dependency | Version |
| --- | --- |
| [Fabric API](https://modrinth.com/mod/fabric-api/version/3dM0X6ou) | 0.155.3+26.1.2 or newer |

### Hard Mode

The first launch creates `config/jrftl.properties`. Set `enableHardMode=true`
in your instance's config for single-player or in the server's config for
multiplayer. Restart the game or server to apply the change.

With Hard Mode enabled, craft four rotten flesh in a 2×2 square to make one
Prepared Flesh, then cook it in a furnace or smoker to get one leather.

![Four rotten flesh in a 2×2 square craft one Prepared Flesh](prep_flash_crafting.png)

## Build from source

Check out the `fabric-26.1` branch, set `JAVA_HOME` to a JDK 25 installation,
and run the Gradle wrapper from the repository root.

**Windows**

```powershell
.\gradlew.bat clean build
```

**macOS and Linux**

```sh
./gradlew clean build
```

The playable JAR is `fabric/build/libs/jrftl-26.1-fabric-1.10.0.jar`.

## Credits and license

Alexander Daum (456Xander) created [the original JRFTL project](https://gitlab.com/456Xander/JRFTL).
The mod and its original releases are listed on [CurseForge](https://www.curseforge.com/minecraft/mc-mods/just-another-rotten-flesh-to-leather-mod).

JRFTL is licensed under the [MIT License](LICENSE).
