# ---------- Étape 1 : compilation avec Maven ----------
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# On copie d'abord le pom.xml : les dépendances sont mises en cache entre deux builds
COPY pom.xml .
RUN mvn -B -q dependency:go-offline

COPY src ./src
RUN mvn -B -q package -DskipTests

# ---------- Étape 2 : image finale (JRE seulement, plus légère) ----------
FROM eclipse-temurin:21-jre
WORKDIR /app

COPY --from=build /app/target/bibliotheque.jar app.jar

# Les paramètres MySQL (DB_URL, DB_USER, DB_PASSWORD) sont fournis par docker-compose
CMD ["java", "-jar", "app.jar"]
