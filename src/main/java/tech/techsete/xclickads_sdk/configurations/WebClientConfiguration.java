package tech.techsete.xclickads_sdk.configurations;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Slf4j
@Configuration("xClickAdsWebClientConfiguration")
public class WebClientConfiguration {

    @Bean(name = "xClickAdsWebClient")
    public WebClient xClickAdsWebClient(@Value("${xclickads.base-url:https://dev-api.maxfullad.com}") String baseUrl,
                                        @Value("${xclickads.origin:}") String origin) {
        return WebClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .defaultHeader(HttpHeaders.USER_AGENT, "Axiabot/1.0")
                .defaultHeaders(headers -> {
                    if (origin != null && !origin.isBlank()) {
                        headers.setOrigin(origin);
                    }
                })
                .filter((request, next) -> next.exchange(request).flatMap(this::handleErrors))
                .build();
    }

    private Mono<ClientResponse> handleErrors(ClientResponse response) {
        if (response.statusCode().is4xxClientError() || response.statusCode().is5xxServerError()) {
            return response.bodyToMono(String.class)
                    .defaultIfEmpty("")
                    .flatMap(errorBody -> {
                        log.error("Erro HTTP {} na chamada à API XClickAds: {}", response.statusCode().value(), errorBody);
                        return Mono.error(new RuntimeException(
                                "Erro ao chamar API XClickAds. HTTP " + response.statusCode().value() + ": " + errorBody
                        ));
                    });
        }
        return Mono.just(response);
    }
}
