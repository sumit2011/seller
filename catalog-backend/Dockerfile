# Build stage
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY common/pom.xml common/
COPY shared/pom.xml shared/
COPY application/pom.xml application/
COPY auth-module/pom.xml auth-module/
COPY seller-module/pom.xml seller-module/
COPY catalog-module/pom.xml catalog-module/
COPY category-module/pom.xml category-module/
COPY product-module/pom.xml product-module/
COPY order-module/pom.xml order-module/
COPY analytics-module/pom.xml analytics-module/
COPY storage-module/pom.xml storage-module/
COPY notification-module/pom.xml notification-module/

RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn clean package -DskipTests -B

# Runtime stage
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/application/target/*.jar app.jar

# Add a non-root user
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
