plugins {
    java
    id("org.springframework.boot") version "4.1.2"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.aryak"
version = "1.0.0-SNAPSHOT"
description = "demo-service"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

repositories {
    mavenLocal()
    mavenCentral()
}

dependencies {

    //implementation("com.aryak:superlib-core:1.0.0-SNAPSHOT")
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    //implementation("com.aryak.wonderlib:wonderlib-core:1.1-SNAPSHOT")
}

tasks.withType<Test> {
    useJUnitPlatform()
}
