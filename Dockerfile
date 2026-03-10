# Stage 1 : Build (utilise JDK pour compiler)
FROM eclipse-temurin:17-jdk AS builder
WORKDIR /app
# Installer Maven
RUN apt-get update && apt-get install -y maven && rm -rf /var/lib/apt/lists/*
# Copier le pom.xml et télécharger les dépendances (cache layer)
COPY pom.xml .
RUN mvn dependency:go-offline -B
# Copier le code source et compiler
COPY src ./src
RUN mvn clean package -DskipTests
# Stage 2 : Runtime (utilise JRE, plus léger)
FROM eclipse-temurin:17-jre
WORKDIR /app
# Installer wget pour le healthcheck
RUN apt-get update && apt-get install -y wget && rm -rf /var/lib/apt/lists/*
# Copier uniquement le JAR depuis le stage builder
COPY --from=builder /app/target/docker-demo-0.0.1-SNAPSHOT.jar docker-demo.jar
# Exposer le port
EXPOSE 8080
# Commande pour lancer l'application
ENTRYPOINT ["java", "-jar", "/app/docker-demo.jar"]