package tech.techsete.xclickads_sdk.configurations;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XClickAdsCredentials {

    @NotBlank(message = "A chave de parceiro da XClickAds é obrigatória.")
    private String partnerApiKey;

    private String bearerToken;
}
