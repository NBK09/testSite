package kz.zhyldam.platform.users.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Request for user registration")
public record RegisterRequest(

        @Schema(description = "User email", example = "user@mail.com")
        @Email(message = "Email must be valid")
        @NotBlank(message = "Email is required")
        String email,

        @Schema(description = "User password", example = "qwerty123")
        @NotBlank(message = "Password is required")
        @Size(min = 6, max = 72, message = "Password length must be between 6 and 72 characters")
        String password
) {
}