# Southern Aura

A responsive makeup artistry website built with Java 21, Spring Boot and Maven. The project is packaged as an **executable WAR**.

## Requirements

- JDK 21 or later
- Maven 3.9 or later

## Build the WAR

```bash
mvn clean package
```

Build output:

```
target/southern-aura.war
```

## Run it as an executable application

```bash
java -jar target/southern-aura.war
```

Open [http://localhost:8080](http://localhost:8080).

## Deploy to external Tomcat

The WAR also supports deployment to a compatible Jakarta EE 10 / Servlet 6.0 container, such as Tomcat 10.1. The Spring Boot servlet initializer is configured for external-container deployment.

## Project structure

- `src/main/java/com/southernaura/SouthernAuraApplication.java` — Java application entry point
- `src/main/resources/static/index.html` — website homepage and styling
- `pom.xml` — Maven dependencies and WAR packaging configuration
