package tech.techsete.xclickads_sdk.dtos.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tech.techsete.xclickads_sdk.enums.AccountType;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterUserRequest {

    @Email(message = "O e-mail deve ser válido.")
    @NotBlank(message = "O e-mail é obrigatório.")
    @JsonProperty("email")
    private String email;

    @NotBlank(message = "O nome é obrigatório.")
    @JsonProperty("name")
    private String name;

    @NotBlank(message = "O sobrenome é obrigatório.")
    @JsonProperty("lastName")
    private String lastName;

    @NotNull(message = "O tipo de conta é obrigatório.")
    @JsonProperty("typeAccount")
    private AccountType typeAccount;

    @JsonProperty("companyName")
    private String companyName;

    @NotBlank(message = "O telefone é obrigatório.")
    @JsonProperty("phoneNumber")
    private String phoneNumber;

    @NotBlank(message = "Os detalhes de publicidade são obrigatórios.")
    @JsonProperty("advertisingDetails")
    private String advertisingDetails;

    @AssertTrue(message = "Os termos de uso devem ser aceitos.")
    @NotNull(message = "O aceite dos termos de uso é obrigatório.")
    @JsonProperty("termsOfUse")
    private Boolean termsOfUse;

    @JsonProperty("language")
    private String language;
}
