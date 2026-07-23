plugins {
	id("net.fabricmc.fabric-loom")
}

version = providers.gradleProperty("mod_version").get()
group = providers.gradleProperty("maven_group").get()

loom {
	splitEnvironmentSourceSets()

	mods {
		register("removedeepdark") {
			sourceSet(sourceSets.main.get())
			sourceSet(sourceSets.getByName("client"))
		}
	}
}

dependencies {
	minecraft("com.mojang:minecraft:${providers.gradleProperty("minecraft_version").get()}")
	implementation("net.fabricmc:fabric-loader:${providers.gradleProperty("loader_version").get()}")
}

tasks.processResources {
	val version = version
	inputs.property("version", version)

	filesMatching("fabric.mod.json") {
		expand("version" to version)
	}
}

tasks.withType<JavaCompile>().configureEach {
	options.release = 25
}

java {
	withSourcesJar()

	sourceCompatibility = JavaVersion.VERSION_25
	targetCompatibility = JavaVersion.VERSION_25
}

tasks.jar {
	val projectName = project.name
	inputs.property("projectName", projectName)

	duplicatesStrategy = DuplicatesStrategy.EXCLUDE

	// Include raw .java source code directly inside the output JAR for full open-source visibility
	from(sourceSets.main.get().allSource)
	from(sourceSets.getByName("client").allSource)

	from("LICENSE") {
		rename { "${it}_$projectName" }
	}
}

// Disable any remapping tasks dynamically so the JAR remains un-obfuscated (named Mojang mappings)
tasks.matching { it.name.startsWith("remap") }.configureEach {
	enabled = false
}
