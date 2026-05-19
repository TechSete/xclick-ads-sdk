package tech.techsete.xclickads_sdk.dtos.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.core.io.Resource;
import tech.techsete.xclickads_sdk.enums.AdType;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateAdRequest {

    @NotBlank(message = "O nome do anúncio é obrigatório.")
    private String name;

    @NotNull(message = "O tipo do anúncio é obrigatório.")
    private AdType type;

    private String link;
    private String media;
    private Resource file;
}
