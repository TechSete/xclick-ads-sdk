package tech.techsete.xclickads_sdk.services;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import tech.techsete.xclickads_sdk.configurations.XClickAdsCredentials;
import tech.techsete.xclickads_sdk.dtos.request.LoginRequest;
import tech.techsete.xclickads_sdk.dtos.request.RegisterUserRequest;
import tech.techsete.xclickads_sdk.dtos.response.LoginResponse;
import tech.techsete.xclickads_sdk.dtos.response.RegisterUserResponse;

@Slf4j
@Service(value = "xClickAdsSDKAuthService")
@Validated
public class AuthService extends XClickAdsServiceSupport {

    public AuthService(@Qualifier("xClickAdsWebClient") WebClient webClient) {
        super(webClient);
    }

    public RegisterUserResponse register(@Valid RegisterUserRequest request,
                                         @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                         @Valid XClickAdsCredentials credentials) {
        return registerAsync(request, credentials).block();
    }

    public Mono<RegisterUserResponse> registerAsync(@Valid RegisterUserRequest request,
                                                    @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                                    @Valid XClickAdsCredentials credentials) {
        log.debug("Registrando usuário via integração XClickAds");

        return webClient().post()
                .uri("/integrations/register")
                .headers(headers -> applyPartnerHeaders(headers, credentials))
                .bodyValue(request)
                .retrieve()
                .bodyToMono(RegisterUserResponse.class);
    }

    public LoginResponse login(@Valid LoginRequest request,
                               @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                               @Valid XClickAdsCredentials credentials) {
        return loginAsync(request, credentials).block();
    }

    public Mono<LoginResponse> loginAsync(@Valid LoginRequest request,
                                          @NotNull(message = "As credenciais da XClickAds são obrigatórias.")
                                          @Valid XClickAdsCredentials credentials) {
        log.debug("Autenticando usuário via integração XClickAds");

        return webClient().post()
                .uri("/integrations/auth/login")
                .headers(headers -> applyPartnerHeaders(headers, credentials))
                .bodyValue(request)
                .retrieve()
                .bodyToMono(LoginResponse.class);
    }
}
