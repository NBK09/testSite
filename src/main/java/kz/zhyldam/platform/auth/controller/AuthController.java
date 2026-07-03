package kz.zhyldam.platform.auth.controller; // объявляет пакет, в котором находится этот Java-файл

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import kz.zhyldam.platform.auth.service.AuthService;
import kz.zhyldam.platform.common.error.ErrorResponse;
import kz.zhyldam.platform.users.DTO.response.AuthResponse;
import kz.zhyldam.platform.users.DTO.request.LoginRequest;
import kz.zhyldam.platform.users.DTO.request.RegisterRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController // применяет аннотацию @RestController к следующему элементу
@RequestMapping("/api/auth") // применяет аннотацию @RequestMapping к следующему элементу
@Tag(name = "Auth", description = "Authentication API") // применяет аннотацию @Tag к следующему элементу
/**
 * AuthController — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class AuthController { // объявляет класс и открывает его область ответственности

    private final AuthService authService; // объявляет неизменяемую зависимость или поле класса

    public AuthController(AuthService authService) { // открывает тело метода, конструктора или управляющего блока
        this.authService = authService; // выполняет присваивание или настройку значения
    } // закрывает текущий блок кода

    @Operation( // применяет аннотацию @Operation к следующему элементу
            summary = "Register user", // выполняет присваивание или настройку значения
            description = "Creates new user account and returns JWT token" // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "200", // выполняет присваивание или настройку значения
            description = "User registered", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = AuthResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "400", // выполняет присваивание или настройку значения
            description = "Validation error", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "409", // выполняет присваивание или настройку значения
            description = "Email already exists", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @PostMapping("/register") // применяет аннотацию @PostMapping к следующему элементу
    public ResponseEntity<AuthResponse> register( // объявляет поле, метод или вложенный элемент класса
            @Valid @RequestBody RegisterRequest request // применяет аннотацию @Valid @RequestBody RegisterRequest request к следующему элементу
    ) { // открывает область видимости элемента
        return ResponseEntity.ok(authService.register(request)); // возвращает результат из метода
    } // закрывает текущий блок кода

    @Operation( // применяет аннотацию @Operation к следующему элементу
            summary = "Login user", // выполняет присваивание или настройку значения
            description = "Authenticates user by email and password and returns JWT token" // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "200", // выполняет присваивание или настройку значения
            description = "User authenticated", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = AuthResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "400", // выполняет присваивание или настройку значения
            description = "Validation error", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "401", // выполняет присваивание или настройку значения
            description = "Invalid credentials", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @PostMapping("/login") // применяет аннотацию @PostMapping к следующему элементу
    public ResponseEntity<AuthResponse> login( // объявляет поле, метод или вложенный элемент класса
            @Valid @RequestBody LoginRequest request // применяет аннотацию @Valid @RequestBody LoginRequest request к следующему элементу
    ) { // открывает область видимости элемента
        return ResponseEntity.ok(authService.login(request)); // возвращает результат из метода
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
