package kz.zhyldam.platform.users.DTO.response; // объявляет пакет, в котором находится этот Java-файл

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Authentication response") // применяет аннотацию @Schema к следующему элементу
/**
 * AuthResponse — record-класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public record AuthResponse( // объявляет record-класс и открывает его область ответственности

        @Schema(description = "JWT access token") // применяет аннотацию @Schema к следующему элементу
        String token, // задает очередной аргумент или элемент списка

        @Schema(description = "Token type", example = "Bearer") // применяет аннотацию @Schema к следующему элементу
        String tokenType // содержит часть объявления или выражения Java-кода
) { // открывает область видимости элемента
    public static AuthResponse bearer(String token) { // открывает тело метода, конструктора или управляющего блока
        return new AuthResponse(token, "Bearer"); // возвращает результат из метода
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
