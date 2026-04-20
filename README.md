# Demo

A Spring Boot application demonstrating API interaction for the Bajaj Finserv hiring challenge.

## Prerequisites

- Java 17
- Maven

## Building and Running

1. Clone or download the project.
2. Navigate to the project directory.
3. Run the application using Maven:

   ```bash
   mvn spring-boot:run
   ```

   Or package and run the JAR:

   ```bash
   mvn clean package
   java -jar target/demo-0.0.1-SNAPSHOT.jar
   ```

## Description

This application performs the following steps on startup:

1. Sends a POST request to the API endpoint `https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA` with sample user data.
2. Receives a webhook URL and access token in the response.
3. Sends a PUT request to the webhook URL with a predefined SQL query and the access token.

The SQL query in `ApiService.java` is a sample query that needs to be modified according to the challenge requirements.

## Project Structure

- `src/main/java/com/example/demo/DemoApplication.java`: Main Spring Boot application class.
- `src/main/java/com/example/demo/ApiService.java`: Service class handling the API interactions.
- `src/main/java/com/example/demo/StartupRunner.java`: CommandLineRunner that executes the flow on startup.
- `src/main/java/com/example/demo/Model/`: Model classes for request and response bodies.

## Dependencies

- Spring Boot Web MVC
- Lombok (for reducing boilerplate code)

## License

This project is for demonstration purposes.