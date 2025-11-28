plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("javax.annotation:javax.annotation-api:1.3.2")
    // Основний Spring Context
    implementation("org.springframework:spring-context:6.2.7")

    implementation("org.springframework:spring-aop:6.1.2")
    implementation("org.aspectj:aspectjrt:1.9.21")
    implementation("org.aspectj:aspectjweaver:1.9.21")

    // Для роботи з XML-бінами
    implementation("org.springframework:spring-beans:6.2.10")

    // Properties файли
    implementation("org.springframework:spring-core:6.2.11")

    // Тести
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

tasks.test {
    useJUnitPlatform()
}
