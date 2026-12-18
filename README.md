# Agent SDK

A small Ollama SDK built on Spring AI's Ollama model module. It does not use Spring Boot or require Boot auto-configuration.

## Build and install locally

```sh
./mvnw clean install
```

This installs `com.company.ai:agent-sdk:1.0.0-SNAPSHOT` in the local Maven repository.

## Use from Java

Add the dependency to another Maven project's `pom.xml`:

```xml
<dependency>
    <groupId>com.company.ai</groupId>
    <artifactId>agent-sdk</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>
```

Ollama must be running at the default URL `http://localhost:11434`, or pass a different base URL to the constructor.

```java
import com.company.ai.OllamaClient;

public class Example {
    public static void main(String[] args) throws Exception {
        OllamaClient client = new OllamaClient();
        String answer = client.generate("llama3.2", "Explain Java in simple words");
        System.out.println(answer);
    }
}
```