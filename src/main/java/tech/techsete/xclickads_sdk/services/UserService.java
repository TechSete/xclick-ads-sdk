package tech.techsete.xclickads_sdk.services;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import tech.techsete.xclickads_sdk.configurations.XClickAdsCredentials;

@Service(value = "xClickAdsSDKUserService")
@Validated
public class UserService extends XClickAdsServiceSupport {

    public UserService(@Qualifier("xClickAdsWebClient") WebClient webClient) {
        super(webClient);
    }

    public JsonNode me(@NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                       @Valid XClickAdsCredentials credentials) {
        return meAsync(credentials).block();
    }

    public Mono<JsonNode> meAsync(@NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                  @Valid XClickAdsCredentials credentials) {
        return webClient().get()
                .uri("/integrations/me")
                .headers(headers -> applyAuthenticatedHeaders(headers, credentials))
                .retrieve()
                .bodyToMono(JsonNode.class);
    }
}
