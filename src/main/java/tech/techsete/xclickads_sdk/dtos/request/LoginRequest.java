package tech.techsete.xclickads_sdk.dtos.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {

    @NotBlank(message = "O usuário é obrigatório.")
    @JsonProperty("username")
    private String username;

    @NotBlank(message = "A senha é obrigatória.")
    @JsonProperty("password")
    private String password;
}
