pluginManagement {
    repositories {
        maven {
            name = "Forge"
            url = uri("https://maven.minecraftforge.net/")
        }
        maven {
            name = "Sponge"
            url = uri("https://repo.spongepowered.org/repository/maven-public/")
        }
        maven {
            name = "Fabric"
            url = uri("https://maven.fabricmc.net/")
        }
        maven {
            name = "NeoForged"
            url = uri("https://maven.neoforged.net/releases")
        }
        gradlePluginPortal()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "TebexPlugin"

// Paper port: only the Paper-relevant modules are built by default.
// The other platforms can be enabled with -Ptebex.allPlatforms=true
listOf(
    "sdk",
    "bukkit",
    "folia"
).forEach(::include)

if (providers.gradleProperty("tebex.allPlatforms").orNull == "true") {
    listOf(
        "bungeecord",
        "velocity",
        "fabric-26.1",
        "fabric-26.2",
        "forge-1.20.1",
        "forge-1.21.1",
        "neoforge-1.20.2",
        "neoforge-1.21.1",
        "neoforge-26.1",
        "forge-26.1"
    ).forEach(::include)
}
