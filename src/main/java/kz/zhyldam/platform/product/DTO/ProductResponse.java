package kz.zhyldam.platform.product.DTO; // объявляет пакет, в котором находится этот Java-файл

import io.swagger.v3.oas.annotations.media.Schema;
import kz.zhyldam.platform.product.ProductCategory;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "Product response") // применяет аннотацию @Schema к следующему элементу
/**
 * ProductResponse — record-класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public record ProductResponse( // объявляет record-класс и открывает его область ответственности

        Long id, @Schema(description = "Product name", example = "iPhone 15") // выполняет присваивание или настройку значения
        String name, // задает очередной аргумент или элемент списка

        @Schema(description = "Product description", example = "Apple iPhone 15 128GB Black") // применяет аннотацию @Schema к следующему элементу
        String description, // задает очередной аргумент или элемент списка

        @Schema(description = "Product price", example = "799.99") // применяет аннотацию @Schema к следующему элементу
        BigDecimal price, // задает очередной аргумент или элемент списка

        @Schema(description = "Available quantity in stock", example = "10") // применяет аннотацию @Schema к следующему элементу
        Integer stockQuantity, // задает очередной аргумент или элемент списка

        @Schema(description = "Product brand", example = "Apple") // применяет аннотацию @Schema к следующему элементу
        String brand, // задает очередной аргумент или элемент списка

        @Schema(description = "Product category", example = "SMARTPHONES") // применяет аннотацию @Schema к следующему элементу
        ProductCategory category, // задает очередной аргумент или элемент списка

        @Schema(description = "Product active status", example = "true") // применяет аннотацию @Schema к следующему элементу
        Boolean active, // задает очередной аргумент или элемент списка

        @Schema(description = "Product creation date") // применяет аннотацию @Schema к следующему элементу
        LocalDateTime createdAt, // задает очередной аргумент или элемент списка

        @Schema(description = "Product last update date") // применяет аннотацию @Schema к следующему элементу
        LocalDateTime updatedAt // содержит часть объявления или выражения Java-кода
) { // открывает область видимости элемента
} // закрывает текущий блок кода
