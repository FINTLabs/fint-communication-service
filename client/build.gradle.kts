plugins {
    id("library-conventions")
}

dependencies {
    api(project(":model"))

    compileOnly(platform(libs.spring.boot.dependencies))
    compileOnly("org.springframework:spring-web")
    compileOnly("org.springframework:spring-webflux")
    compileOnly("io.projectreactor:reactor-core")

    testImplementation(platform(libs.spring.boot.dependencies))
    testImplementation(platform(libs.jackson3.bom))
    testImplementation("org.springframework:spring-context")
    testImplementation("org.springframework:spring-web")
    testImplementation("org.springframework:spring-webflux")
    testImplementation("io.projectreactor:reactor-core")
    testImplementation("tools.jackson.module:jackson-module-kotlin")
    testImplementation("org.skyscreamer:jsonassert")
    testImplementation(kotlin("test-junit5"))
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}
