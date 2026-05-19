package tech.techsete.xclickads_sdk.services;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import reactor.core.publisher.Mono;
import tech.techsete.xclickads_sdk.configurations.XClickAdsCredentials;
import tech.techsete.xclickads_sdk.dtos.request.CreateAdRequest;
import tech.techsete.xclickads_sdk.dtos.request.UpdateAdRequest;

@Slf4j
@Service(value = "xClickAdsSDKAdService")
@Validated
public class AdService extends XClickAdsServiceSupport {

    public AdService(@Qualifier("xClickAdsWebClient") WebClient webClient) {
        super(webClient);
    }

    public JsonNode create(@NotBlank(message = "O ID da campanha é obrigatório.") String campaignId,
                           @Valid CreateAdRequest request,
                           @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                           @Valid XClickAdsCredentials credentials) {
        return createAsync(campaignId, request, credentials).block();
    }

    public Mono<JsonNode> createAsync(@NotBlank(message = "O ID da campanha é obrigatório.") String campaignId,
                                      @Valid CreateAdRequest request,
                                      @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                      @Valid XClickAdsCredentials credentials) {
        log.debug("Criando anúncio para campanha {} na XClickAds", campaignId);

        MultiValueMap<String, Object> body = multipart();
        body.add("name", request.getName());
        body.add("type", request.getType().getValue());
        addIfPresent(body, "link", request.getLink());
        addIfPresent(body, "media", request.getMedia());
        addIfPresent(body, "file", request.getFile());

        return webClient().post()
                .uri("/integrations/campaigns/{campaignId}/ads", campaignId)
                .contentType(multipartFormData())
                .headers(headers -> applyAuthenticatedHeaders(headers, credentials))
                .body(multipartInserter(body))
                .retrieve()
                .bodyToMono(JsonNode.class);
    }

    public JsonNode retrieveBannerById(@NotBlank(message = "O ID do banner é obrigatório.") String bannerId,
                                       @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                       @Valid XClickAdsCredentials credentials) {
        return retrieveBannerByIdAsync(bannerId, credentials).block();
    }

    public Mono<JsonNode> retrieveBannerByIdAsync(@NotBlank(message = "O ID do banner é obrigatório.") String bannerId,
                                                  @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                                  @Valid XClickAdsCredentials credentials) {
        return webClient().get()
                .uri("/integrations/banners/{bannerId}", bannerId)
                .headers(headers -> applyAuthenticatedHeaders(headers, credentials))
                .retrieve()
                .bodyToMono(JsonNode.class);
    }

    public JsonNode update(@NotBlank(message = "O ID do anúncio é obrigatório.") String adId,
                           @Valid UpdateAdRequest request,
                           @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                           @Valid XClickAdsCredentials credentials) {
        return updateAsync(adId, request, credentials).block();
    }

    public Mono<JsonNode> updateAsync(@NotBlank(message = "O ID do anúncio é obrigatório.") String adId,
                                      @Valid UpdateAdRequest request,
                                      @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                      @Valid XClickAdsCredentials credentials) {
        log.debug("Atualizando anúncio {} na XClickAds", adId);

        MultiValueMap<String, Object> body = multipart();
        addIfPresent(body, "name", request.getName());
        addIfPresent(body, "link", request.getLink());
        addIfPresent(body, "media", request.getMedia());
        addIfPresent(body, "file", request.getFile());

        return webClient().patch()
                .uri("/integrations/ads/{adId}", adId)
                .contentType(multipartFormData())
                .headers(headers -> applyAuthenticatedHeaders(headers, credentials))
                .body(multipartInserter(body))
                .retrieve()
                .bodyToMono(JsonNode.class);
    }

    private void addIfPresent(MultiValueMap<String, Object> body, String key, Object value) {
        if (value != null) {
            body.add(key, value);
        }
    }
}
