# DIO Spring Boot - Final Project 05: Spring AI (budgeting)

## Introduction

This final module applies Spring AI in a budgeting API while preserving the same layered architecture used across the track.

The goal is to integrate AI capabilities without bypassing domain and use case boundaries.

## Code Context

The project processes voice commands to create and query financial transactions.

Primary flow:

1. Client uploads an audio file.
2. Audio is transcribed into text.
3. The model selects an application tool/use case.
4. The use case persists or queries transaction data.
5. The final response is converted to audio.

## Project Structure

- `src/main/java/dio/budgeting/domain`
  - Domain model and repository contract.
- `src/main/java/dio/budgeting/application`
  - Use cases used by both REST and AI tool calling.
- `src/main/java/dio/budgeting/infrastructure`
  - HTTP adapters, JPA adapters, and integration glue.

## Module-Specific Topics

### Speech-to-text

- Uses `TranscriptionModel` for audio transcription.
- Model settings are configured in `application.properties`.

### Tool calling

- `ChatClient` registers use-case tools.
- `@Tool` methods expose business capabilities to the model.

### Text-to-speech

- `TextToSpeechModel` produces MP3 output from final text.
- AI endpoint returns generated audio.

## Spring AI Documentation

- Spring AI Reference: https://docs.spring.io/spring-ai/reference/index.html
- ChatModel API: https://docs.spring.io/spring-ai/reference/api/chatmodel.html
- ChatClient API: https://docs.spring.io/spring-ai/reference/api/chatclient.html
- Tools API: https://docs.spring.io/spring-ai/reference/api/tools.html
- Audio Transcriptions API: https://docs.spring.io/spring-ai/reference/api/audio/transcriptions.html
- Audio Speech API: https://docs.spring.io/spring-ai/reference/api/audio/speech.html

## Shared Architecture References

Common architecture concepts are documented in the root README:

- [DDD layers](../README.md#ddd-layered-architecture)
- [Class vs record](../README.md#java-class-vs-java-record-in-domain-modeling)
- [Strong typed identifiers](../README.md#strong-typed-identifiers)
- [Repository pattern](../README.md#repository-pattern)
- [Use cases and Clean Architecture](../README.md#use-cases-and-clean-architecture)
- [Docker Compose support](../README.md#docker-compose-support-in-development)

## How to Run

Set your OpenAI API key:

```bash
export OPENAI_API_KEY="your_api_key_here"
```

Run the application and tests:

```bash
./gradlew bootRun
./gradlew test
```

## Notes

- Educational final project focused on AI plus architectural discipline.
- External provider integration tests may require active credentials.
 

---

## Project Improvements

This project was enhanced with domain-level transaction validation and automated unit testing.

### Transaction Validation

The Transaction class now validates financial data before creating a transaction:

- Rejects null, empty, or blank descriptions.
- Rejects zero-value transactions.
- Requires a valid transaction category.
- Preserves support for negative amounts.

### Automated Unit Tests

JUnit 5 tests were added to verify valid transactions and invalid input scenarios.

### Continuous Integration

GitHub Actions was configured to automatically compile the project and execute transaction validation tests using Java 25 and Gradle.

### Test Results

- Build status: SUCCESSFUL
- Gradle execution time: 39 seconds
- Workflow duration: 54 seconds

To run the transaction unit tests locally:

```bash
./gradlew test --tests "dio.budgeting.TransactionTest"
```

### Technologies Used

- Java 25
- Spring Boot
- Spring AI
- OpenAI API
- Gradle
- Lombok
- JUnit 5
- GitHub Actions
- Docker
- MySQL

### Learning Outcomes

This challenge provided practical experience with:

- Domain-Driven Design (DDD).
- Business rule validation.
- Exception handling.
- Automated unit testing.
- Continuous Integration (CI).
- Artificial intelligence integration with Spring Boot.

### Credits

Based on the original DIO Spring Boot Learning Track, with additional transaction validation and automated testing improvements implemented by Binn3.
