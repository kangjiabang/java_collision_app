# 构建阶段：使用 Maven 镜像构建应用
FROM maven:3.9.4-eclipse-temurin-17 as build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean install -DskipTests

# 运行阶段：使用轻量 JDK 镜像运行应用
FROM eclipse-temurin:17-jdk-jammy

WORKDIR /app

COPY --from=build /app/target/collision-app-1.0.jar ./app.jar

ENV SPRING_PROFILES_ACTIVE=test

ENTRYPOINT ["java", "-jar", "app.jar"]
