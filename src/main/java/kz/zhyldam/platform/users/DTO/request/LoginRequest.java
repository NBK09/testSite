package kz.zhyldam.platform.users.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Request for user login")
public record LoginRequest(

        @Schema(description = "User email", example = "user@mail.com")
        @Email(message = "Email must be valid")
        @NotBlank(message = "Email is required")
        String email,

        @Schema(description = "User password", example = "qwerty123")
        @NotBlank(message = "Password is required")
        String password
) {
}