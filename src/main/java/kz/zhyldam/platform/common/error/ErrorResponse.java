package kz.zhyldam.platform.common.error; // объявляет пакет, в котором находится этот Java-файл

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "Common API error response") // применяет аннотацию @Schema к следующему элементу
/**
 * ErrorResponse — record-класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public record ErrorResponse( // объявляет record-класс и открывает его область ответственности

        @Schema(description = "Error code", example = "PRODUCT_NOT_FOUND") // применяет аннотацию @Schema к следующему элементу
        String code, // задает очередной аргумент или элемент списка

        @Schema(description = "Human-readable error message", example = "Product with id 10 not found") // применяет аннотацию @Schema к следующему элементу
        String message, // задает очередной аргумент или элемент списка

        @Schema(description = "Request path", example = "/api/products/10") // применяет аннотацию @Schema к следующему элементу
        String path, // задает очередной аргумент или элемент списка

        @Schema(description = "Error timestamp") // применяет аннотацию @Schema к следующему элементу
        LocalDateTime timestamp, // задает очередной аргумент или элемент списка

        @Schema(description = "Filed validation errors") // применяет аннотацию @Schema к следующему элементу
        List<FieldErrorResponse> filedErrors // создает локальную переменную и присваивает ей значение
) { // открывает область видимости элемента

    public static ErrorResponse of(String code, String message, String path) { // открывает тело метода, конструктора или управляющего блока
        return new ErrorResponse( // возвращает результат из метода
                code, // задает очередной аргумент или элемент списка
                message, // задает очередной аргумент или элемент списка
                path, // задает очередной аргумент или элемент списка
                LocalDateTime.now(), // задает очередной аргумент или элемент списка
                List.of() // продолжает вызов метода или объявление параметров
        ); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

    public static ErrorResponse validation(String message, String path, List<FieldErrorResponse> filedErrors) { // открывает тело метода, конструктора или управляющего блока
        return new ErrorResponse( // возвращает результат из метода
                "VALIDATION_ERROR", // задает очередной аргумент или элемент списка
                message, // задает очередной аргумент или элемент списка
                path, // задает очередной аргумент или элемент списка
                LocalDateTime.now(), // задает очередной аргумент или элемент списка
                filedErrors // содержит часть объявления или выражения Java-кода
        ); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
