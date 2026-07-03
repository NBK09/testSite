package kz.zhyldam.platform.users.controller; // объявляет пакет, в котором находится этот Java-файл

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

@Validated // применяет аннотацию @Validated к следующему элементу
@RestController // применяет аннотацию @RestController к следующему элементу
@RequestMapping("/api/users") // применяет аннотацию @RequestMapping к следующему элементу
@Tag(name = "Users", description = "User API") // применяет аннотацию @Tag к следующему элементу
/**
 * UserController — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class UserController { // объявляет класс и открывает его область ответственности

    private final AppUserRepository appUserRepository; // объявляет неизменяемую зависимость или поле класса

    public UserController(AppUserRepository appUserRepository) { // открывает тело метода, конструктора или управляющего блока
        this.appUserRepository = appUserRepository; // выполняет присваивание или настройку значения
    } // закрывает текущий блок кода

    @GetMapping("/me") // применяет аннотацию @GetMapping к следующему элементу
    @SecurityRequirement(name = OpenApiConfig.BEARER_AUTH) // применяет аннотацию @SecurityRequirement к следующему элементу
    @Operation( // применяет аннотацию @Operation к следующему элементу
            summary = "Get current user", // выполняет присваивание или настройку значения
            description = "Returns current authenticated user information based on JWT token" // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "200", // выполняет присваивание или настройку значения
            description = "Current user found", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = CurrentUserResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "401", // выполняет присваивание или настройку значения
            description = "User is not authenticated", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "404", // выполняет присваивание или настройку значения
            description = "User from token was not found", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    public ResponseEntity<CurrentUserResponse> getCurrentUser(@AuthenticationPrincipal Jwt jwt) { // открывает тело метода, конструктора или управляющего блока
        String email = jwt.getSubject(); // создает локальную переменную и присваивает ей значение

        AppUser user = appUserRepository.findByEmail(email).orElseThrow(() -> new UserNotFoundException(email)); // создает локальную переменную и присваивает ей значение

        CurrentUserResponse currentUserResponse = new CurrentUserResponse( // создает локальную переменную и присваивает ей значение
                user.getId(), // задает очередной аргумент или элемент списка
                user.getEmail(), // задает очередной аргумент или элемент списка
                user.getRole(), // задает очередной аргумент или элемент списка
                user.getActive() // продолжает вызов метода или объявление параметров
        ); // выполняет инструкцию и завершает ее точкой с запятой

        return ResponseEntity.ok(currentUserResponse); // возвращает результат из метода
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
