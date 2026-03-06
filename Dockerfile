# Stage 1: Сборка приложения (используем JDK 25 для компиляции)
FROM eclipse-temurin:25-jdk-jammy AS build
WORKDIR /app

# Копируем файлы Gradle для кэширования зависимостей
COPY build.gradle settings.gradle gradlew ./
COPY gradle ./gradle

# Загружаем зависимости (чтобы кэшировать слой)
RUN ./gradlew dependencies --no-daemon

# Копируем исходный код
COPY src ./src

# Собираем JAR-файл
RUN ./gradlew build -x test --no-daemon

# Stage 2: Runtime-образ
FROM eclipse-temurin:25-jre-jammy
WORKDIR /app

# Копируем собранный JAR из этапа build
COPY --from=build /app/build/libs/*.jar app.jar

# Запуск приложения
ENTRYPOINT ["java", "-jar", "app.jar"]