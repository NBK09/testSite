package kz.zhyldam.platform.cart.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Request for adding product to cart")
public record AddCartItemRequest(

        @Schema(description = "Product id", example = "1")
        @NotNull(message = "Product id is required")
        Long productId,

        @Schema(description = "Product quantity", example = "2")
        @NotNull(message = "Quantity is required")
        @Min(value = 1, message = "Quantity must be greater than 0")
        Integer quantity
) {
}