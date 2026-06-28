package kz.zhyldam.platform.product.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import kz.zhyldam.platform.product.ProductCategory;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "Product response")
public record ProductResponse(

        Long id, @Schema(description = "Product name", example = "iPhone 15")
        String name,

        @Schema(description = "Product description", example = "Apple iPhone 15 128GB Black")
        String description,

        @Schema(description = "Product price", example = "799.99")
        BigDecimal price,

        @Schema(description = "Available quantity in stock", example = "10")
        Integer stockQuantity,

        @Schema(description = "Product brand", example = "Apple")
        String brand,

        @Schema(description = "Product category", example = "SMARTPHONES")
        ProductCategory category,

        @Schema(description = "Product active status", example = "true")
        Boolean active,

        @Schema(description = "Product creation date")
        LocalDateTime createdAt,

        @Schema(description = "Product last update date")
        LocalDateTime updatedAt
) {
}
