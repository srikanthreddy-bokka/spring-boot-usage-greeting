/*
package org.starter.usage;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
@Service
public class WebClientUser {

    private final WebClient webClient;

    public WebClientUser(WebClient webClient) {
        this.webClient = webClient;
    }

    public String fetchExample() {
        // Simple GET to a public echo service; returns raw JSON as String
        return webClient.get()
                .uri("https://postman-echo.com/get?foo1=bar1")
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}

*/
