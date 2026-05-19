package tech.techsete.xclickads_sdk.dtos.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterUserResponse {

    @JsonProperty("user")
    private User user;

    @JsonProperty("generatedPassword")
    private String generatedPassword;

    @JsonProperty("token")
    private String token;

    @JsonProperty("message")
    private String message;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class User {
        private UUID id;
        private String username;
        private String name;
        private String email;
        private String status;
        private Boolean active;
        private Boolean registeredViaPartner;
        private UUID partnerId;
        private OffsetDateTime createdAt;
        private OffsetDateTime updatedAt;
    }
}
