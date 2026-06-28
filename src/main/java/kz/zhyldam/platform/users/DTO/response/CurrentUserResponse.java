package kz.zhyldam.platform.users.DTO.response;

import io.swagger.v3.oas.annotations.media.Schema;
import kz.zhyldam.platform.users.Role;

@Schema(description = "Current User response")
public record CurrentUserResponse(
        @Schema(description = "User id")
        Long id,

        @Schema(description = "User email")
        String email,

        @Schema(description = "User role")
        Role role,

        @Schema(description = "Account status active")
        Boolean active
) {
}
