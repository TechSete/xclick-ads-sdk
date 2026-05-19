package tech.techsete.xclickads_sdk.services;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import tech.techsete.xclickads_sdk.configurations.XClickAdsCredentials;

import java.util.Map;

@Service(value = "xClickAdsSDKStatisticsService")
@Validated
public class StatisticsService extends XClickAdsServiceSupport {

    public StatisticsService(@Qualifier("xClickAdsWebClient") WebClient webClient) {
        super(webClient);
    }

    public JsonNode getCampaignsStats(Map<String, ?> queryParams,
                                      @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                      @Valid XClickAdsCredentials credentials) {
        return getCampaignsStatsAsync(queryParams, credentials).block();
    }

    public Mono<JsonNode> getCampaignsStatsAsync(Map<String, ?> queryParams,
                                                 @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                                 @Valid XClickAdsCredentials credentials) {
        return get("/integrations/campaigns/stats", queryParams, credentials);
    }

    public JsonNode getCampaignStatisticsByZone(@NotBlank(message = "O ID da campanha é obrigatório.") String campaignId,
                                                Map<String, ?> queryParams,
                                                @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                                @Valid XClickAdsCredentials credentials) {
        return getCampaignStatisticsByZoneAsync(campaignId, queryParams, credentials).block();
    }

    public Mono<JsonNode> getCampaignStatisticsByZoneAsync(@NotBlank(message = "O ID da campanha é obrigatório.") String campaignId,
                                                           Map<String, ?> queryParams,
                                                           @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                                           @Valid XClickAdsCredentials credentials) {
        return get("/integrations/campaigns/" + campaignId + "/statistics-by-zone", queryParams, credentials);
    }

    public JsonNode getCampaignDailyStats(@NotBlank(message = "O ID da campanha é obrigatório.") String campaignId,
                                          Map<String, ?> queryParams,
                                          @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                          @Valid XClickAdsCredentials credentials) {
        return getCampaignDailyStatsAsync(campaignId, queryParams, credentials).block();
    }

    public Mono<JsonNode> getCampaignDailyStatsAsync(@NotBlank(message = "O ID da campanha é obrigatório.") String campaignId,
                                                     Map<String, ?> queryParams,
                                                     @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                                     @Valid XClickAdsCredentials credentials) {
        return get("/integrations/campaigns/" + campaignId + "/stats/daily", queryParams, credentials);
    }

    public JsonNode getCampaignZoneStats(@NotBlank(message = "O ID da campanha é obrigatório.") String campaignId,
                                         Map<String, ?> queryParams,
                                         @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                         @Valid XClickAdsCredentials credentials) {
        return getCampaignZoneStatsAsync(campaignId, queryParams, credentials).block();
    }

    public Mono<JsonNode> getCampaignZoneStatsAsync(@NotBlank(message = "O ID da campanha é obrigatório.") String campaignId,
                                                    Map<String, ?> queryParams,
                                                    @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                                    @Valid XClickAdsCredentials credentials) {
        return get("/integrations/campaigns/" + campaignId + "/stats/zones", queryParams, credentials);
    }

    public JsonNode getBannerDailyStats(@NotBlank(message = "O ID do banner é obrigatório.") String bannerId,
                                        Map<String, ?> queryParams,
                                        @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                        @Valid XClickAdsCredentials credentials) {
        return getBannerDailyStatsAsync(bannerId, queryParams, credentials).block();
    }

    public Mono<JsonNode> getBannerDailyStatsAsync(@NotBlank(message = "O ID do banner é obrigatório.") String bannerId,
                                                   Map<String, ?> queryParams,
                                                   @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                                   @Valid XClickAdsCredentials credentials) {
        return get("/integrations/banners/" + bannerId + "/stats/daily", queryParams, credentials);
    }

    public JsonNode getBannerHourlyStatsByDate(@NotBlank(message = "O ID do banner é obrigatório.") String bannerId,
                                               @NotBlank(message = "A data é obrigatória.") String date,
                                               Map<String, ?> queryParams,
                                               @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                               @Valid XClickAdsCredentials credentials) {
        return getBannerHourlyStatsByDateAsync(bannerId, date, queryParams, credentials).block();
    }

    public Mono<JsonNode> getBannerHourlyStatsByDateAsync(@NotBlank(message = "O ID do banner é obrigatório.") String bannerId,
                                                          @NotBlank(message = "A data é obrigatória.") String date,
                                                          Map<String, ?> queryParams,
                                                          @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                                          @Valid XClickAdsCredentials credentials) {
        return get("/integrations/banners/" + bannerId + "/stats/daily/" + date, queryParams, credentials);
    }

    private Mono<JsonNode> get(String path, Map<String, ?> queryParams, XClickAdsCredentials credentials) {
        return webClient().get()
                .uri(uriWithQuery(path, queryParams))
                .headers(headers -> applyAuthenticatedHeaders(headers, credentials))
                .retrieve()
                .bodyToMono(JsonNode.class);
    }
}
