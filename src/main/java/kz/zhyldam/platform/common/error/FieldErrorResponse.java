package kz.zhyldam.platform.common.error; // объявляет пакет, в котором находится этот Java-файл

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Filed validation error") // применяет аннотацию @Schema к следующему элементу
/**
 * FieldErrorResponse — record-класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public record FieldErrorResponse( // объявляет record-класс и открывает его область ответственности

        @Schema(description = "Filed name", example = "price") // применяет аннотацию @Schema к следующему элементу
        String filed, // задает очередной аргумент или элемент списка

        @Schema(description = "Validation message", example = "Price must be greater that 0") // применяет аннотацию @Schema к следующему элементу
        String message, // задает очередной аргумент или элемент списка

        @Schema(description = "Rejected value", example = "-100") // применяет аннотацию @Schema к следующему элементу
        Object rejectedValue // содержит часть объявления или выражения Java-кода

) { // открывает область видимости элемента
} // закрывает текущий блок кода
