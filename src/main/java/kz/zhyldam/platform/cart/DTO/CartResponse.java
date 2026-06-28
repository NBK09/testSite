package kz.zhyldam.platform.cart.DTO;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.List;

@Schema(description = "Cart response")
public record CartResponse(

        @Schema(description = "Cart id", example = "1")
        Long cartId,

        @Schema(description = "Cart items")
        List<CartItemResponse> items,

        @Schema(description = "Total cart price", example = "1799.97")
        BigDecimal totalPrice
) {
}