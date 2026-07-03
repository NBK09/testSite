package kz.zhyldam.platform.cart.DTO; // объявляет пакет, в котором находится этот Java-файл

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Request for adding product to cart") // применяет аннотацию @Schema к следующему элементу
/**
 * AddCartItemRequest — record-класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public record AddCartItemRequest( // объявляет record-класс и открывает его область ответственности

        @Schema(description = "Product id", example = "1") // применяет аннотацию @Schema к следующему элементу
        @NotNull(message = "Product id is required") // применяет аннотацию @NotNull к следующему элементу
        Long productId, // задает очередной аргумент или элемент списка

        @Schema(description = "Product quantity", example = "2") // применяет аннотацию @Schema к следующему элементу
        @NotNull(message = "Quantity is required") // применяет аннотацию @NotNull к следующему элементу
        @Min(value = 1, message = "Quantity must be greater than 0") // применяет аннотацию @Min к следующему элементу
        Integer quantity // содержит часть объявления или выражения Java-кода
) { // открывает область видимости элемента
} // закрывает текущий блок кода
