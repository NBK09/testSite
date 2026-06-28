package kz.zhyldam.platform.cart.DTO;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(description = "Cart item response")
public record CartItemResponse(

        @Schema(description = "Product id", example = "1")
        Long productId,

        @Schema(description = "Product name", example = "iPhone 15")
        String productName,

        @Schema(description = "Product brand", example = "Apple")
        String brand,

        @Schema(description = "Product price", example = "799.99")
        BigDecimal price,

        @Schema(description = "Quantity in cart", example = "2")
        Integer quantity,

        @Schema(description = "Total price for this item", example = "1599.98")
        BigDecimal totalPrice
) {
}