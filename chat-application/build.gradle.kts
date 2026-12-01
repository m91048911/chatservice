plugins {
    id("org.springframework.boot")
}

dependencies {
    implementation(project(":chat-domain"))
    implementation(project(":chat-persistence"))
    implementation(project(":chat-websocket"))
    implementation(project(":chat-api"))
    implementation("org.springframework.boot:spring-boot-starter")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.springframework.boot:spring-boot-starter-data-redis")
}