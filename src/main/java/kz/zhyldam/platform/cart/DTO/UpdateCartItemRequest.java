package kz.zhyldam.platform.cart.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Request for updating cart item quantity")
public record UpdateCartItemRequest(

        @Schema(description = "New product quantity", example = "3")
        @NotNull(message = "Quantity is required")
        @Min(value = 1, message = "Quantity must be greater than 0")
        Integer quantity
) {
}