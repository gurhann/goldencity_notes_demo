FROM maven:3.9.9-eclipse-temurin-17
WORKDIR /app

COPY pom.xml .
RUN mvn -DskipTests dependency:go-offline

COPY src ./src
EXPOSE 8080

CMD ["mvn", "-DskipTests", "spring-boot:run"]

