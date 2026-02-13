package com.company.ticket.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import com.company.ticket.security.internal.InternalTokenProvider;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class InternalUserClient {

    private final WebClient webClient;
    private final InternalTokenProvider tokenProvider;

    public boolean userExists(Long userId) {

        String token = tokenProvider.generateToken();

        try {
            webClient.get().uri("/internal/users/{id}", userId).header("Authorization", "Bearer " + token).retrieve()
                    .toBodilessEntity().block();

            return true;

        } catch (Exception ex) {
            return false;
        }
    }
}
