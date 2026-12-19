package com.company.ai;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;

import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AgentSdkApplicationTests {

	@Test
	void sendsPromptAndReturnsOllamaResponse() throws Exception {
		HttpServer server = HttpServer.create(new InetSocketAddress("localhost", 0), 0);
		server.createContext("/api/chat", exchange -> {
			String requestBody = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
			assertTrue(requestBody.contains("\"model\":\"test-model\""));
			assertTrue(requestBody.contains("\"content\":\"Say hello\""));
			assertTrue(requestBody.contains("\"stream\":false"));
			byte[] response = "{\"model\":\"test-model\",\"message\":{\"role\":\"assistant\",\"content\":\"Hello from Ollama\"},\"done\":true}".getBytes(StandardCharsets.UTF_8);
			exchange.getResponseHeaders().set("Content-Type", "application/json");
			exchange.sendResponseHeaders(200, response.length);
			exchange.getResponseBody().write(response);
			exchange.close();
		});
		server.start();

		try {
			OllamaClient client = new OllamaClient("http://localhost:" + server.getAddress().getPort());
			assertEquals("Hello from Ollama", client.generate("test-model", "Say hello"));
		} finally {
			server.stop(0);
		}
	}
}
