# Paso 1: Compilar la aplicación usando Maven
FROM maven:3.9.6-eclipse-temurin-21 AS build
COPY . .
RUN ./mvnw clean package -DskipTests

# Paso 2: Ejecutar la aplicación usando Java 21
FROM eclipse-temurin:21-jre-jammy
COPY --from=build /target/*.jar app.jar
EXPOSE 8080

# Forzamos a que Java escuche en el puerto dinámico de Render y no se apague
CMD ["java", "-Dserver.port=${PORT:8080}", "-jar", "app.jar"]