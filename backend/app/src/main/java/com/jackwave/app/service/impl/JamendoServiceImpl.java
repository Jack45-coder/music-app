package com.jackwave.app.service.impl;

import com.jackwave.app.dto.JamendoResponse;
import com.jackwave.app.service.JamendoService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;


@Service
public class JamendoServiceImpl implements JamendoService {

    private final WebClient jamendoWebClient;

    @Value("${jamendo.client-id}")
    private String clientId;

    public JamendoServiceImpl(WebClient jamendoWebClient) {
        this.jamendoWebClient = jamendoWebClient;
    }

    @Override
    public JamendoResponse getTracks(){
        return jamendoWebClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/tracks")
                        .queryParam("client_id", clientId)
                        .queryParam("format", "json")
                        .queryParam("limit", 10)
                        .build()
                )
                .retrieve()
                .bodyToMono(JamendoResponse.class)
                .block();
    }
}
