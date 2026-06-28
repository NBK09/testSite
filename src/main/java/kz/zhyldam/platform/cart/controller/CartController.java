package kz.zhyldam.platform.cart.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import kz.zhyldam.platform.cart.DTO.AddCartItemRequest;
import kz.zhyldam.platform.cart.DTO.CartResponse;
import kz.zhyldam.platform.cart.DTO.UpdateCartItemRequest;
import kz.zhyldam.platform.cart.service.CartService;
import kz.zhyldam.platform.common.error.ErrorResponse;
import kz.zhyldam.platform.config.OpenApiConfig;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@Validated
@RestController
@RequestMapping("/api/cart")
@Tag(name = "Cart", description = "Cart manager API")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @SecurityRequirement(name = OpenApiConfig.BEARER_AUTH)
    @GetMapping
    @Operation(
            summary = "Get cart",
            description = "Returns information about the current state of the cart."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Cart found",
            content = @Content(schema = @Schema(implementation = CartResponse.class))
    )
    @ApiResponse(
            responseCode = "401",
            description = "User is not authenticated",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
    )
    public ResponseEntity<CartResponse> getCart(@AuthenticationPrincipal Jwt jwt) {
        return ResponseEntity.ok(cartService.getCart(jwt));
    }

    @SecurityRequirement(name = OpenApiConfig.BEARER_AUTH)
    @PostMapping("/items")
    @Operation(
            summary = "Add product to cart",
            description = "Adding a product to the cart"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Add cart items",
            content = @Content(schema = @Schema(implementation = CartResponse.class))
    )
    @ApiResponse(
            responseCode = "401",
            description = "User is not authenticated",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
    )
    @ApiResponse(
            responseCode = "400",
            description = "Validation error",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
    )
    public ResponseEntity<CartResponse> addProductInCart(@AuthenticationPrincipal Jwt jwt
            , @Valid @RequestBody AddCartItemRequest request) {
        return ResponseEntity.ok(cartService.addItem(jwt, request));
    }

    @SecurityRequirement(name = OpenApiConfig.BEARER_AUTH)
    @PutMapping("/items/{productId}")
    @Operation(
            summary = "Update cart",
            description = "Updates quantity of a product in the current user's cart"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Update cart",
            content = @Content(schema = @Schema(implementation = CartResponse.class))
    )
    @ApiResponse(
            responseCode = "401",
            description = "User is not authenticated",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
    )
    @ApiResponse(
            responseCode = "400",
            description = "Validation error",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
    )
    @ApiResponse(
            responseCode = "404",
            description = "Product not found",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
    )
    public ResponseEntity<CartResponse> updateCart(
            @AuthenticationPrincipal Jwt jwt,
            @Parameter(description = "Product id", example = "1")
            @PathVariable("productId")
            @Positive(message = "Product id must be positive")
            Long productId,
            @Valid @RequestBody UpdateCartItemRequest request) {
        CartResponse updateCart = cartService.updateItemQuantity(jwt, productId, request);
        return ResponseEntity.ok(updateCart);
    }

    @SecurityRequirement(name = OpenApiConfig.BEARER_AUTH)
    @DeleteMapping("/items/{productId}")
    @Operation(
            summary = "Remove product from cart",
            description = "Removing items from cart"
    )
    @ApiResponse(
            responseCode = "204",
            description = "Remove item"
    )
    @ApiResponse(
            responseCode = "401",
            description = "User is not authenticated",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
    )
    @ApiResponse(
            responseCode = "404",
            description = "Product not found",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
    )
    public ResponseEntity<Void> deleteItemFormCart(
            @AuthenticationPrincipal Jwt jwt,
            @Parameter(description = "Product id", example = "1")
            @PathVariable("productId")
            @Positive(message = "Product id must be positive")
            Long productId) {
        cartService.removeItem(jwt, productId);
        return ResponseEntity.noContent().build();
    }
}
