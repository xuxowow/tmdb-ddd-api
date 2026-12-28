FROM eclipse-temurin:25-jdk AS builder
WORKDIR /workspace

COPY gradlew build.gradle.kts settings.gradle.kts ./
COPY gradle gradle
RUN ./gradlew dependencies --no-daemon

COPY src src
RUN ./gradlew bootJar --no-daemon

FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=builder /workspace/build/libs/*.jar app.jar
USER 1000
ENTRYPOINT ["java", "-jar", "app.jar"]
