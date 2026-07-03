package kz.zhyldam.platform.cart.DTO; // объявляет пакет, в котором находится этот Java-файл

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Request for updating cart item quantity") // применяет аннотацию @Schema к следующему элементу
/**
 * UpdateCartItemRequest — record-класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public record UpdateCartItemRequest( // объявляет record-класс и открывает его область ответственности

        @Schema(description = "New product quantity", example = "3") // применяет аннотацию @Schema к следующему элементу
        @NotNull(message = "Quantity is required") // применяет аннотацию @NotNull к следующему элементу
        @Min(value = 1, message = "Quantity must be greater than 0") // применяет аннотацию @Min к следующему элементу
        Integer quantity // содержит часть объявления или выражения Java-кода
) { // открывает область видимости элемента
} // закрывает текущий блок кода
