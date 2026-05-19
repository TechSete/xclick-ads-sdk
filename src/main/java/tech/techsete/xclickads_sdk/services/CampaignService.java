package tech.techsete.xclickads_sdk.services;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import tech.techsete.xclickads_sdk.configurations.XClickAdsCredentials;
import tech.techsete.xclickads_sdk.dtos.request.CampaignRequest;
import tech.techsete.xclickads_sdk.dtos.request.UpdateCampaignRequest;

@Slf4j
@Service(value = "xClickAdsSDKCampaignService")
@Validated
public class CampaignService extends XClickAdsServiceSupport {

    public CampaignService(@Qualifier("xClickAdsWebClient") WebClient webClient) {
        super(webClient);
    }

    public JsonNode create(@Valid CampaignRequest request,
                           @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                           @Valid XClickAdsCredentials credentials) {
        return createAsync(request, credentials).block();
    }

    public Mono<JsonNode> createAsync(@Valid CampaignRequest request,
                                      @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                      @Valid XClickAdsCredentials credentials) {
        log.debug("Criando campanha na XClickAds");

        return webClient().post()
                .uri("/integrations/campaigns")
                .headers(headers -> applyAuthenticatedHeaders(headers, credentials))
                .bodyValue(request)
                .retrieve()
                .bodyToMono(JsonNode.class);
    }

    public JsonNode retrieveByCampaignId(@NotBlank(message = "O ID da campanha é obrigatório.") String campaignId,
                                         @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                         @Valid XClickAdsCredentials credentials) {
        return retrieveByCampaignIdAsync(campaignId, credentials).block();
    }

    public Mono<JsonNode> retrieveByCampaignIdAsync(@NotBlank(message = "O ID da campanha é obrigatório.") String campaignId,
                                                    @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                                    @Valid XClickAdsCredentials credentials) {
        return webClient().get()
                .uri("/integrations/campaigns/{campaignId}", campaignId)
                .headers(headers -> applyAuthenticatedHeaders(headers, credentials))
                .retrieve()
                .bodyToMono(JsonNode.class);
    }

    public JsonNode update(@NotBlank(message = "O ID da campanha é obrigatório.") String campaignId,
                           @Valid UpdateCampaignRequest request,
                           @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                           @Valid XClickAdsCredentials credentials) {
        return updateAsync(campaignId, request, credentials).block();
    }

    public Mono<JsonNode> updateAsync(@NotBlank(message = "O ID da campanha é obrigatório.") String campaignId,
                                      @Valid UpdateCampaignRequest request,
                                      @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                      @Valid XClickAdsCredentials credentials) {
        log.debug("Atualizando campanha {} na XClickAds", campaignId);

        return webClient().patch()
                .uri("/integrations/campaigns/{campaignId}", campaignId)
                .headers(headers -> applyAuthenticatedHeaders(headers, credentials))
                .bodyValue(request)
                .retrieve()
                .bodyToMono(JsonNode.class);
    }
}
