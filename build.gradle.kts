plugins {
    kotlin("jvm") version "1.9.25"
    kotlin("plugin.spring") version "1.9.25"
    id("org.springframework.boot") version "3.5.7"
    id("io.spring.dependency-management") version "1.1.7"
    id("org.jooq.jooq-codegen-gradle") version "3.19.27"
}

group = "com.sayildiz"
version = "0.0.1-SNAPSHOT"
description = "springWithJooQAndKotlin"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

configurations {
    compileOnly {
        extendsFrom(configurations.annotationProcessor.get())
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-jooq")
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    compileOnly("org.projectlombok:lombok")
    developmentOnly("org.springframework.boot:spring-boot-devtools")

    // --- PostgreSQL Specific Dependencies ---
    // Runtime dependency for the Spring Boot application
    runtimeOnly("org.postgresql:postgresql")
    // Codegen dependency for jOOQ to connect to PostgreSQL during build
    jooqCodegen("org.postgresql:postgresql")

    annotationProcessor("org.projectlombok:lombok")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}

// When using Kotlin
tasks.named("compileKotlin") {
    dependsOn(tasks.named("jooqCodegen"))
}

// Add the jooq configuration block
jooq {
    configuration {
        // Configure the JDBC connection for PostgreSQL
        jdbc {
            driver = "org.postgresql.Driver"
            // *** IMPORTANT: Update the URL, user, and password to match your PostgreSQL instance. ***
            // Example URL assuming local deployment on default port, connecting to a database named 'mydatabase'
            url = "jdbc:postgresql://localhost:5432/mydb"
            user = "postgres" // Or your specific PostgreSQL username
            password = "postgres" // Or your specific PostgreSQL password
        }

        // Configure the jOOQ Generator
        generator {
            // Configure the database properties
            database {
                // Specify the database dialect (Postgres is correct)
                name = "org.jooq.meta.postgres.PostgresDatabase"

                // The schema(s) to include. 'public' is the default for PostgreSQL
                includes = ".*"
                excludes = ""
                inputSchema = "public" // Default PostgreSQL schema name
            }

            // Configure the target location for generated code
            target {
                packageName = "com.sayildiz.springWithJooQAndKotlin.jooq.generated" // Use your actual package name
                directory = "build/generated-src/jooq/main"
            }

            generate {}
        }
    }
}