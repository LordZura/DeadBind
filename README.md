# DeadBind

A Fabric mod for Minecraft: Java Edition 26.2.

## Requirements

- JDK 25 or newer (the code is compiled for Java 25)
- Nothing else: the Gradle wrapper downloads Gradle and every dependency

## Versions

| Component     | Version        |
|---------------|----------------|
| Minecraft     | 26.2           |
| Fabric Loader | 0.20.1         |
| Fabric API    | 0.161.1+26.2   |
| Fabric Loom   | 1.19-SNAPSHOT  |
| Gradle        | 9.8.2          |
| Java          | 25             |

## Build

```sh
./gradlew build
```

The mod jar is written to `build/libs/deadbind-<version>.jar`.
On Windows, use `gradlew.bat` instead of `./gradlew`.

## Run in development

```sh
./gradlew runClient   # start a Minecraft client with the mod loaded
./gradlew runServer   # start a dedicated server with the mod loaded
```

## Layout

- `src/main/java`: shared code, entrypoint `com.lordzura.deadbind.DeadBind`
- `src/client/java`: client-only code, entrypoint `com.lordzura.deadbind.client.DeadBindClient`
- `src/main/resources/fabric.mod.json`: mod metadata
- `gradle.properties`: Minecraft, Loader and Fabric API versions
