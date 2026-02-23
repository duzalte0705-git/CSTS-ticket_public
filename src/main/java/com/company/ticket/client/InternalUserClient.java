package com.company.ticket.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import com.company.ticket.security.internal.InternalTokenProvider;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class InternalUserClient {

    private final WebClient userWebClient; // Injected from WebClientConfig
    private final InternalTokenProvider tokenProvider;

    public boolean userExists(Long userId) {
        String token = tokenProvider.generateToken();

        try {
            userWebClient.get().uri("/internal/users/{id}", userId) // Appends to the base URL
                    .header("Authorization", "Bearer " + token).retrieve().toBodilessEntity().block(); // Blocking call
                                                                                                       // since this is
                                                                                                       // likely a
                                                                                                       // non-reactive
                                                                                                       // service
            return true;
        } catch (Exception ex) {
            return false;
        }
    }
}