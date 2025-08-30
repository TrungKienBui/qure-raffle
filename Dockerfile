# Stage 1: Build .jar
FROM eclipse-temurin:21-jdk AS build
LABEL authors="trungkien"
WORKDIR /app
COPY . .
# Cấp quyền cho mvnw
RUN chmod +x mvnw
RUN ./mvnw clean package -DskipTests

# Stage 2: Run app
FROM eclipse-temurin:21-jdk
WORKDIR /app
# Lấy file jar từ build stage
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
