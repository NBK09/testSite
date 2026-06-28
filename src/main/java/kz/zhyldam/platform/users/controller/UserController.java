package kz.zhyldam.platform.users.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import kz.zhyldam.platform.common.error.ErrorResponse;
import kz.zhyldam.platform.common.exception.UserNotFoundException;
import kz.zhyldam.platform.config.OpenApiConfig;
import kz.zhyldam.platform.users.DTO.response.CurrentUserResponse;
import kz.zhyldam.platform.users.model.AppUser;
import kz.zhyldam.platform.users.repository.AppUserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/api/users")
@Tag(name = "Users", description = "User API")
public class UserController {

    private final AppUserRepository appUserRepository;

    public UserController(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    @GetMapping("/me")
    @SecurityRequirement(name = OpenApiConfig.BEARER_AUTH)
    @Operation(
            summary = "Get current user",
            description = "Returns current authenticated user information based on JWT token"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Current user found",
            content = @Content(schema = @Schema(implementation = CurrentUserResponse.class))
    )
    @ApiResponse(
            responseCode = "401",
            description = "User is not authenticated",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
    )
    @ApiResponse(
            responseCode = "404",
            description = "User from token was not found",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
    )
    public ResponseEntity<CurrentUserResponse> getCurrentUser(@AuthenticationPrincipal Jwt jwt) {
        String email = jwt.getSubject();

        AppUser user = appUserRepository.findByEmail(email).orElseThrow(() -> new UserNotFoundException(email));

        CurrentUserResponse currentUserResponse = new CurrentUserResponse(
                user.getId(),
                user.getEmail(),
                user.getRole(),
                user.getActive()
        );

        return ResponseEntity.ok(currentUserResponse);
    }
}
