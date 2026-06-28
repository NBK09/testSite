package kz.zhyldam.platform.product.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import kz.zhyldam.platform.product.ProductCategory;

import java.math.BigDecimal;

@Schema(description = "Request for product creation")
public record ProductCreateRequest(

        @Schema(description = "Product name", example = "iPhone 15")
        @NotBlank(message = "Product name is required")
        String name,

        @Schema(description = "Product description", example = "Apple iPhone 15 128GB Black")
        String description,

        @Schema(description = "Product price", example = "799.99")
        @NotNull(message = "Price is required")
        @DecimalMin(value = "0.01", message = "Price must be greater than 0")
        BigDecimal price,

        @Schema(description = "Available quantity in stock", example = "10")
        @NotNull(message = "Stock quantity is required")
        @Min(value = 0, message = "Stock quantity cannot be negative")
        Integer stockQuantity,

        @Schema(description = "Product brand", example = "Apple")
        @NotBlank(message = "Brand is required")
        String brand,

        @Schema(description = "Product category", example = "SMARTPHONES")
        @NotNull(message = "Category is required")
        ProductCategory category
) {
}
