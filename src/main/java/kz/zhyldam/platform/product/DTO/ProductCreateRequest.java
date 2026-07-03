package kz.zhyldam.platform.product.DTO; // объявляет пакет, в котором находится этот Java-файл

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import kz.zhyldam.platform.product.ProductCategory;

import java.math.BigDecimal;

@Schema(description = "Request for product creation") // применяет аннотацию @Schema к следующему элементу
/**
 * ProductCreateRequest — record-класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public record ProductCreateRequest( // объявляет record-класс и открывает его область ответственности

        @Schema(description = "Product name", example = "iPhone 15") // применяет аннотацию @Schema к следующему элементу
        @NotBlank(message = "Product name is required") // применяет аннотацию @NotBlank к следующему элементу
        String name, // задает очередной аргумент или элемент списка

        @Schema(description = "Product description", example = "Apple iPhone 15 128GB Black") // применяет аннотацию @Schema к следующему элементу
        String description, // задает очередной аргумент или элемент списка

        @Schema(description = "Product price", example = "799.99") // применяет аннотацию @Schema к следующему элементу
        @NotNull(message = "Price is required") // применяет аннотацию @NotNull к следующему элементу
        @DecimalMin(value = "0.01", message = "Price must be greater than 0") // применяет аннотацию @DecimalMin к следующему элементу
        BigDecimal price, // задает очередной аргумент или элемент списка

        @Schema(description = "Available quantity in stock", example = "10") // применяет аннотацию @Schema к следующему элементу
        @NotNull(message = "Stock quantity is required") // применяет аннотацию @NotNull к следующему элементу
        @Min(value = 0, message = "Stock quantity cannot be negative") // применяет аннотацию @Min к следующему элементу
        Integer stockQuantity, // задает очередной аргумент или элемент списка

        @Schema(description = "Product brand", example = "Apple") // применяет аннотацию @Schema к следующему элементу
        @NotBlank(message = "Brand is required") // применяет аннотацию @NotBlank к следующему элементу
        String brand, // задает очередной аргумент или элемент списка

        @Schema(description = "Product category", example = "SMARTPHONES") // применяет аннотацию @Schema к следующему элементу
        @NotNull(message = "Category is required") // применяет аннотацию @NotNull к следующему элементу
        ProductCategory category // содержит часть объявления или выражения Java-кода
) { // открывает область видимости элемента
} // закрывает текущий блок кода
