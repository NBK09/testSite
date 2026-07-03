package kz.zhyldam.platform.product.DTO; // объявляет пакет, в котором находится этот Java-файл

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import kz.zhyldam.platform.product.ProductCategory;

import java.math.BigDecimal;

/**
 * ProductUpdateRequest — record-класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public record ProductUpdateRequest( // объявляет record-класс и открывает его область ответственности
        @NotBlank(message = "Product name is required") // применяет аннотацию @NotBlank к следующему элементу
        String name, // задает очередной аргумент или элемент списка

        String description, // задает очередной аргумент или элемент списка

        @NotNull(message = "Price is required") // применяет аннотацию @NotNull к следующему элементу
        @DecimalMin(value = "0.01", message = "Price must be greater than 0") // применяет аннотацию @DecimalMin к следующему элементу
        BigDecimal price, // задает очередной аргумент или элемент списка

        @NotNull(message = "Stock quantity is required") // применяет аннотацию @NotNull к следующему элементу
        @Min(value = 0, message = "Stock quantity cannot be negative") // применяет аннотацию @Min к следующему элементу
        Integer stockQuantity, // задает очередной аргумент или элемент списка

        @NotBlank(message = "Brand is required") // применяет аннотацию @NotBlank к следующему элементу
        String brand, // задает очередной аргумент или элемент списка

        @NotNull(message = "Category is required") // применяет аннотацию @NotNull к следующему элементу
        ProductCategory category // содержит часть объявления или выражения Java-кода
) { // открывает область видимости элемента
} // закрывает текущий блок кода
