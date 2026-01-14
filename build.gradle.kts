plugins {
  id("java-library")
  alias(libs.plugins.run.paper)
  alias(libs.plugins.spotless)
}

repositories {
  maven("https://repo.papermc.io/repository/maven-public/")
  maven("https://repo.skriptlang.org/releases")
  maven("https://jitpack.io") {
    mavenContent {
      includeModule(libs.tab.api.get().group, libs.tab.api.get().module.name)
    }
  }
}

dependencies {
  compileOnly(libs.paper.api)
  compileOnly(libs.tab.api)
  compileOnly(libs.skript)
}

java {
  toolchain.languageVersion = JavaLanguageVersion.of(21)
}

spotless {
  java {
    leadingTabsToSpaces(2)
    removeUnusedImports()
    forbidWildcardImports()
    licenseHeaderFile(rootDir.resolve("HEADER"))
  }
}

tasks {
  runServer {
    minecraftVersion(libs.versions.minecraft.get())
    jvmArgs("-Xmx2G", "-Xms2G", "-Dcom.mojang.eula.agree=true")

    downloadPlugins {
      modrinth("tab-was-taken", "5.4.0")
      github("SkriptLang", "Skript", "2.14.0-pre2", "Skript-2.14.0-pre2.jar")
    }
  }

  processResources {
    val properties = mapOf(
      "version" to version,
      "apiVersion" to libs.versions.paper.api.get()
    )
    filesMatching("paper-plugin.yml") {
      expand(properties)
    }
  }
}
