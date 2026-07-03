package kz.zhyldam.platform.cart.controller; // объявляет пакет, в котором находится этот Java-файл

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


@Validated // применяет аннотацию @Validated к следующему элементу
@RestController // применяет аннотацию @RestController к следующему элементу
@RequestMapping("/api/cart") // применяет аннотацию @RequestMapping к следующему элементу
@Tag(name = "Cart", description = "Cart manager API") // применяет аннотацию @Tag к следующему элементу
/**
 * CartController — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class CartController { // объявляет класс и открывает его область ответственности

    private final CartService cartService; // объявляет неизменяемую зависимость или поле класса

    public CartController(CartService cartService) { // открывает тело метода, конструктора или управляющего блока
        this.cartService = cartService; // выполняет присваивание или настройку значения
    } // закрывает текущий блок кода

    @SecurityRequirement(name = OpenApiConfig.BEARER_AUTH) // применяет аннотацию @SecurityRequirement к следующему элементу
    @GetMapping // применяет аннотацию @GetMapping к следующему элементу
    @Operation( // применяет аннотацию @Operation к следующему элементу
            summary = "Get cart", // выполняет присваивание или настройку значения
            description = "Returns information about the current state of the cart." // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "200", // выполняет присваивание или настройку значения
            description = "Cart found", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = CartResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "401", // выполняет присваивание или настройку значения
            description = "User is not authenticated", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    public ResponseEntity<CartResponse> getCart(@AuthenticationPrincipal Jwt jwt) { // открывает тело метода, конструктора или управляющего блока
        return ResponseEntity.ok(cartService.getCart(jwt)); // возвращает результат из метода
    } // закрывает текущий блок кода

    @SecurityRequirement(name = OpenApiConfig.BEARER_AUTH) // применяет аннотацию @SecurityRequirement к следующему элементу
    @PostMapping("/items") // применяет аннотацию @PostMapping к следующему элементу
    @Operation( // применяет аннотацию @Operation к следующему элементу
            summary = "Add product to cart", // выполняет присваивание или настройку значения
            description = "Adding a product to the cart" // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "200", // выполняет присваивание или настройку значения
            description = "Add cart items", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = CartResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "401", // выполняет присваивание или настройку значения
            description = "User is not authenticated", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "400", // выполняет присваивание или настройку значения
            description = "Validation error", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    public ResponseEntity<CartResponse> addProductInCart(@AuthenticationPrincipal Jwt jwt // объявляет поле, метод или вложенный элемент класса
            , @Valid @RequestBody AddCartItemRequest request) { // открывает область видимости элемента
        return ResponseEntity.ok(cartService.addItem(jwt, request)); // возвращает результат из метода
    } // закрывает текущий блок кода

    @SecurityRequirement(name = OpenApiConfig.BEARER_AUTH) // применяет аннотацию @SecurityRequirement к следующему элементу
    @PutMapping("/items/{productId}") // применяет аннотацию @PutMapping к следующему элементу
    @Operation( // применяет аннотацию @Operation к следующему элементу
            summary = "Update cart", // выполняет присваивание или настройку значения
            description = "Updates quantity of a product in the current user's cart" // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "200", // выполняет присваивание или настройку значения
            description = "Update cart", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = CartResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "401", // выполняет присваивание или настройку значения
            description = "User is not authenticated", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "400", // выполняет присваивание или настройку значения
            description = "Validation error", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "404", // выполняет присваивание или настройку значения
            description = "Product not found", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    public ResponseEntity<CartResponse> updateCart( // объявляет поле, метод или вложенный элемент класса
            @AuthenticationPrincipal Jwt jwt, // применяет аннотацию @AuthenticationPrincipal Jwt jwt, к следующему элементу
            @Parameter(description = "Product id", example = "1") // применяет аннотацию @Parameter к следующему элементу
            @PathVariable("productId") // применяет аннотацию @PathVariable к следующему элементу
            @Positive(message = "Product id must be positive") // применяет аннотацию @Positive к следующему элементу
            Long productId, // задает очередной аргумент или элемент списка
            @Valid @RequestBody UpdateCartItemRequest request) { // применяет аннотацию @Valid @RequestBody UpdateCartItemRequest request) { к следующему элементу
        CartResponse updateCart = cartService.updateItemQuantity(jwt, productId, request); // создает локальную переменную и присваивает ей значение
        return ResponseEntity.ok(updateCart); // возвращает результат из метода
    } // закрывает текущий блок кода

    @SecurityRequirement(name = OpenApiConfig.BEARER_AUTH) // применяет аннотацию @SecurityRequirement к следующему элементу
    @DeleteMapping("/items/{productId}") // применяет аннотацию @DeleteMapping к следующему элементу
    @Operation( // применяет аннотацию @Operation к следующему элементу
            summary = "Remove product from cart", // выполняет присваивание или настройку значения
            description = "Removing items from cart" // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "204", // выполняет присваивание или настройку значения
            description = "Remove item" // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "401", // выполняет присваивание или настройку значения
            description = "User is not authenticated", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "404", // выполняет присваивание или настройку значения
            description = "Product not found", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    public ResponseEntity<Void> deleteItemFormCart( // объявляет поле, метод или вложенный элемент класса
            @AuthenticationPrincipal Jwt jwt, // применяет аннотацию @AuthenticationPrincipal Jwt jwt, к следующему элементу
            @Parameter(description = "Product id", example = "1") // применяет аннотацию @Parameter к следующему элементу
            @PathVariable("productId") // применяет аннотацию @PathVariable к следующему элементу
            @Positive(message = "Product id must be positive") // применяет аннотацию @Positive к следующему элементу
            Long productId) { // открывает область видимости элемента
        cartService.removeItem(jwt, productId); // выполняет инструкцию и завершает ее точкой с запятой
        return ResponseEntity.noContent().build(); // возвращает результат из метода
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
