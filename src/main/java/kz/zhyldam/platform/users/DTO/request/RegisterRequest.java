package kz.zhyldam.platform.users.DTO.request; // объявляет пакет, в котором находится этот Java-файл

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Request for user registration") // применяет аннотацию @Schema к следующему элементу
/**
 * RegisterRequest — record-класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public record RegisterRequest( // объявляет record-класс и открывает его область ответственности

        @Schema(description = "User email", example = "user@mail.com") // применяет аннотацию @Schema к следующему элементу
        @Email(message = "Email must be valid") // применяет аннотацию @Email к следующему элементу
        @NotBlank(message = "Email is required") // применяет аннотацию @NotBlank к следующему элементу
        String email, // задает очередной аргумент или элемент списка

        @Schema(description = "User password", example = "qwerty123") // применяет аннотацию @Schema к следующему элементу
        @NotBlank(message = "Password is required") // применяет аннотацию @NotBlank к следующему элементу
        @Size(min = 6, max = 72, message = "Password length must be between 6 and 72 characters") // применяет аннотацию @Size к следующему элементу
        String password // содержит часть объявления или выражения Java-кода
) { // открывает область видимости элемента
} // закрывает текущий блок кода
