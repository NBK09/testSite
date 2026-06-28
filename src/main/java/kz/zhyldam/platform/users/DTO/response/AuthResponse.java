package kz.zhyldam.platform.users.DTO.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Authentication response")
public record AuthResponse(

        @Schema(description = "JWT access token")
        String token,

        @Schema(description = "Token type", example = "Bearer")
        String tokenType
) {
    public static AuthResponse bearer(String token) {
        return new AuthResponse(token, "Bearer");
    }
}