package kz.zhyldam.platform.cart.DTO; // объявляет пакет, в котором находится этот Java-файл

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(description = "Cart item response") // применяет аннотацию @Schema к следующему элементу
/**
 * CartItemResponse — record-класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public record CartItemResponse( // объявляет record-класс и открывает его область ответственности

        @Schema(description = "Product id", example = "1") // применяет аннотацию @Schema к следующему элементу
        Long productId, // задает очередной аргумент или элемент списка

        @Schema(description = "Product name", example = "iPhone 15") // применяет аннотацию @Schema к следующему элементу
        String productName, // задает очередной аргумент или элемент списка

        @Schema(description = "Product brand", example = "Apple") // применяет аннотацию @Schema к следующему элементу
        String brand, // задает очередной аргумент или элемент списка

        @Schema(description = "Product price", example = "799.99") // применяет аннотацию @Schema к следующему элементу
        BigDecimal price, // задает очередной аргумент или элемент списка

        @Schema(description = "Quantity in cart", example = "2") // применяет аннотацию @Schema к следующему элементу
        Integer quantity, // задает очередной аргумент или элемент списка

        @Schema(description = "Total price for this item", example = "1599.98") // применяет аннотацию @Schema к следующему элементу
        BigDecimal totalPrice // содержит часть объявления или выражения Java-кода
) { // открывает область видимости элемента
} // закрывает текущий блок кода
