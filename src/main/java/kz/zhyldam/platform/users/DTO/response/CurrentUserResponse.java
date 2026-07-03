package kz.zhyldam.platform.users.DTO.response; // объявляет пакет, в котором находится этот Java-файл

import io.swagger.v3.oas.annotations.media.Schema;
import kz.zhyldam.platform.users.Role;

@Schema(description = "Current User response") // применяет аннотацию @Schema к следующему элементу
/**
 * CurrentUserResponse — record-класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public record CurrentUserResponse( // объявляет record-класс и открывает его область ответственности
        @Schema(description = "User id") // применяет аннотацию @Schema к следующему элементу
        Long id, // задает очередной аргумент или элемент списка

        @Schema(description = "User email") // применяет аннотацию @Schema к следующему элементу
        String email, // задает очередной аргумент или элемент списка

        @Schema(description = "User role") // применяет аннотацию @Schema к следующему элементу
        Role role, // задает очередной аргумент или элемент списка

        @Schema(description = "Account status active") // применяет аннотацию @Schema к следующему элементу
        Boolean active // содержит часть объявления или выражения Java-кода
) { // открывает область видимости элемента
} // закрывает текущий блок кода
