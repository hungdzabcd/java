package com.web.web.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.http.HttpStatus;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
public class EmailSender {

    private static final String API_KEY = "re_TmveEj1n_MzRsa2QFrks62VCmrxEvnuvi";

    private final WebClient webClient;

    public EmailSender() {
        this.webClient = WebClient.builder()
                .baseUrl("https://api.resend.com")
                .defaultHeader("Authorization", "Bearer " + API_KEY)
                .defaultHeader("Content-Type", "application/json")
                .build();
    }

    public void sendEmail(String code, String mailTo) {
        try {
            Map<String, Object> requestBody = Map.of(
                    "from", "onboarding@resend.dev", // nhớ verify domain nếu dùng thật
                    "to", mailTo,
                    "subject", "Register code",
                    "html", "<p>Your code: <b>" + code + "</b></p>"
            );

            String response = webClient.post()
                    .uri("/emails")
                    .bodyValue(requestBody)
                    .retrieve()
                    /* .onStatus(HttpStatus::isError, clientResponse ->
                            clientResponse.bodyToMono(String.class)
                                    .flatMap(error -> {
                                        System.out.println("❌ API ERROR: " + error);
                                        return Mono.error(new RuntimeException(error));
                                    })
                    )*/
                    .bodyToMono(String.class)
                    .block();

            System.out.println("✅ Email sent successfully!");
            System.out.println("Response: " + response);

        } catch (Exception e) {
            System.out.println("❌ Send email failed!");
            e.printStackTrace();
        }
    }
}