
plugins {
  kotlin("jvm") version "2.1.0"
  java
}

group   = "me.frank"
version = "1.0-SNAPSHOT"

java {
  toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}

repositories {
  mavenCentral()
}

dependencies {
  implementation    ("io.vavr:vavr:0.10.4")
  implementation    ("io.github.serpro69:kotlin-faker:2.0.0-rc.5")
  implementation    ("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.1")
  testImplementation(kotlin("test"))
  testImplementation("io.strikt:strikt-core:0.34.1")
  testImplementation("io.kotest:kotest-assertions-core:5.5.4")
  testImplementation("org.junit.jupiter:junit-jupiter-params:5.9.1")
}

tasks.test {
  maxHeapSize = "16g"
  useJUnitPlatform()
}
