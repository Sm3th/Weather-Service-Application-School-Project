# Weather Service

A simple weather web application built with **Spring Boot** and **Thymeleaf**.
Search for any city, view simulated weather conditions, and keep a list of
favorite cities. Built as a school project.

> Note: weather values are randomly generated per city for demonstration
> purposes — this app does not call an external weather API.

## Features

- Search weather by city name
- Displays temperature, condition, humidity and wind speed
- Add / remove favorite cities
- Quick "Check Weather" from the favorites list
- Responsive, gradient-styled UI

## Tech Stack

- Java 11
- Spring Boot 2.7 (Web, Thymeleaf, DevTools, Lombok)
- Maven

## Getting Started

### Prerequisites

- JDK 11 or newer
- Maven (or use your IDE's bundled Maven)

### Run

```bash
mvn spring-boot:run
```

Then open <http://localhost:8090> in your browser.

### Build a JAR

```bash
mvn clean package
java -jar target/weather-service-1.0-SNAPSHOT.jar
```

## Project Structure

```
src/main/java/com/weatherapp/
├── WeatherServiceApplication.java   # Application entry point
├── controller/WeatherController.java # Routes: search, favorites
└── model/WeatherData.java            # Weather data model
src/main/resources/
├── application.properties            # Server config (port 8090)
└── templates/index.html              # Thymeleaf UI
```

## Author

İsmet Organ
