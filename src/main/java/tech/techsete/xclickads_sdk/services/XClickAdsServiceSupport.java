package tech.techsete.xclickads_sdk.services;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.UriBuilder;
import tech.techsete.xclickads_sdk.configurations.XClickAdsCredentials;

import java.net.URI;
import java.util.Map;
import java.util.function.Function;

abstract class XClickAdsServiceSupport {

    static final String API_KEY_HEADER = "XCLICK-API-KEY";
    private final WebClient webClient;

    XClickAdsServiceSupport(WebClient webClient) {
        this.webClient = webClient;
    }

    WebClient webClient() {
        return webClient;
    }

    void applyPartnerHeaders(HttpHeaders headers, XClickAdsCredentials credentials) {
        headers.add(API_KEY_HEADER, credentials.getPartnerApiKey());
    }

    void applyAuthenticatedHeaders(HttpHeaders headers, XClickAdsCredentials credentials) {
        applyPartnerHeaders(headers, credentials);
        headers.setBearerAuth(credentials.getBearerToken());
    }

    Function<UriBuilder, URI> uriWithQuery(String path, Map<String, ?> queryParams) {
        return builder -> {
            UriBuilder uriBuilder = builder.path(path);
            if (queryParams != null) {
                queryParams.forEach((key, value) -> {
                    if (value != null) {
                        uriBuilder.queryParam(key, value);
                    }
                });
            }
            return uriBuilder.build();
        };
    }

    MultiValueMap<String, Object> multipart() {
        return new LinkedMultiValueMap<>();
    }

    BodyInserters.MultipartInserter multipartInserter(MultiValueMap<String, Object> body) {
        return BodyInserters.fromMultipartData(body);
    }

    MediaType multipartFormData() {
        return MediaType.MULTIPART_FORM_DATA;
    }
}
