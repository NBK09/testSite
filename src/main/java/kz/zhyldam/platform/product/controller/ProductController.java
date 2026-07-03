package kz.zhyldam.platform.product.controller; // объявляет пакет, в котором находится этот Java-файл

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import kz.zhyldam.platform.common.error.ErrorResponse;
import kz.zhyldam.platform.config.OpenApiConfig;
import kz.zhyldam.platform.product.DTO.ProductCreateRequest;
import kz.zhyldam.platform.product.DTO.ProductResponse;
import kz.zhyldam.platform.product.DTO.ProductUpdateRequest;
import kz.zhyldam.platform.product.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@Validated // применяет аннотацию @Validated к следующему элементу
@RestController // применяет аннотацию @RestController к следующему элементу
@RequestMapping("/api/products") // применяет аннотацию @RequestMapping к следующему элементу
@Tag(name = "Products", description = "Product management API") // применяет аннотацию @Tag к следующему элементу
/**
 * ProductController — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class ProductController { // объявляет класс и открывает его область ответственности

    private final ProductService productService; // объявляет неизменяемую зависимость или поле класса

    public ProductController(ProductService productService) { // открывает тело метода, конструктора или управляющего блока
        this.productService = productService; // выполняет присваивание или настройку значения
    } // закрывает текущий блок кода

    @Operation( // применяет аннотацию @Operation к следующему элементу
            summary = "Get all active products", // выполняет присваивание или настройку значения
            description = "Returns all products with active=true" // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "200", // выполняет присваивание или настройку значения
            description = "Active products found", // выполняет присваивание или настройку значения
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = ProductResponse.class))) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @GetMapping // применяет аннотацию @GetMapping к следующему элементу
    public ResponseEntity<List<ProductResponse>> getAllActiveProducts() { // открывает тело метода, конструктора или управляющего блока
        List<ProductResponse> products = productService.getAllActiveProducts(); // создает локальную переменную и присваивает ей значение
        return ResponseEntity.ok(products); // возвращает результат из метода
    } // закрывает текущий блок кода

    @Operation( // применяет аннотацию @Operation к следующему элементу
            summary = "Get product by id", // выполняет присваивание или настройку значения
            description = "Returns product by id if product exists" // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "200", // выполняет присваивание или настройку значения
            description = "Product found", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = ProductResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "404", // выполняет присваивание или настройку значения
            description = "Product not found", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @GetMapping("/{id}") // применяет аннотацию @GetMapping к следующему элементу
    public ResponseEntity<ProductResponse> getProductById( // объявляет поле, метод или вложенный элемент класса
            @Parameter(description = "Product id", example = "1") // применяет аннотацию @Parameter к следующему элементу
            @PathVariable // применяет аннотацию @PathVariable к следующему элементу
            @Positive(message = "Product id must be positive") // применяет аннотацию @Positive к следующему элементу
            Long id // содержит часть объявления или выражения Java-кода
    ) { // открывает область видимости элемента
        ProductResponse product = productService.getProductById(id); // создает локальную переменную и присваивает ей значение
        return ResponseEntity.ok(product); // возвращает результат из метода
    } // закрывает текущий блок кода

    @SecurityRequirement(name = OpenApiConfig.BEARER_AUTH) // применяет аннотацию @SecurityRequirement к следующему элементу
    @Operation( // применяет аннотацию @Operation к следующему элементу
            summary = "Create product", // выполняет присваивание или настройку значения
            description = "Creates a new product. Later this endpoint will be available only for ADMIN." // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "201", // выполняет присваивание или настройку значения
            description = "Product created", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = ProductResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "400", // выполняет присваивание или настройку значения
            description = "Validation error", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @PostMapping // применяет аннотацию @PostMapping к следующему элементу
    public ResponseEntity<ProductResponse> createProduct( // объявляет поле, метод или вложенный элемент класса
            @Valid @RequestBody ProductCreateRequest request // применяет аннотацию @Valid @RequestBody ProductCreateRequest request к следующему элементу
    ) { // открывает область видимости элемента
        ProductResponse createdProduct = productService.createProduct(request); // создает локальную переменную и присваивает ей значение

        URI location = ServletUriComponentsBuilder // создает локальную переменную и присваивает ей значение
                .fromCurrentRequest() // продолжает вызов метода или объявление параметров
                .path("/{id}") // продолжает вызов метода или объявление параметров
                .buildAndExpand(createdProduct.id()) // продолжает вызов метода или объявление параметров
                .toUri(); // выполняет инструкцию и завершает ее точкой с запятой

        return ResponseEntity // возвращает результат из метода
                .created(location) // продолжает вызов метода или объявление параметров
                .body(createdProduct); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

    @SecurityRequirement(name = OpenApiConfig.BEARER_AUTH) // применяет аннотацию @SecurityRequirement к следующему элементу
    @Operation( // применяет аннотацию @Operation к следующему элементу
            summary = "Update product", // выполняет присваивание или настройку значения
            description = "Updates existing product by id. Later this endpoint will be available only for ADMIN." // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "200", // выполняет присваивание или настройку значения
            description = "Product updated", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = ProductResponse.class)) // выполняет присваивание или настройку значения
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
    @PutMapping("/{id}") // применяет аннотацию @PutMapping к следующему элементу
    public ResponseEntity<ProductResponse> updateProduct( // объявляет поле, метод или вложенный элемент класса
            @Parameter(description = "Product id", example = "1") // применяет аннотацию @Parameter к следующему элементу
            @PathVariable // применяет аннотацию @PathVariable к следующему элементу
            @Positive(message = "Product id must be positive") // применяет аннотацию @Positive к следующему элементу
            Long id, // задает очередной аргумент или элемент списка

            @Valid @RequestBody ProductUpdateRequest request // применяет аннотацию @Valid @RequestBody ProductUpdateRequest request к следующему элементу
    ) { // открывает область видимости элемента
        ProductResponse updatedProduct = productService.updateProduct(id, request); // создает локальную переменную и присваивает ей значение
        return ResponseEntity.ok(updatedProduct); // возвращает результат из метода
    } // закрывает текущий блок кода

    @SecurityRequirement(name = OpenApiConfig.BEARER_AUTH) // применяет аннотацию @SecurityRequirement к следующему элементу
    @Operation( // применяет аннотацию @Operation к следующему элементу
            summary = "Deactivate product", // выполняет присваивание или настройку значения
            description = "Soft deletes product by setting active=false. Later this endpoint will be available only for ADMIN." // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "204", // выполняет присваивание или настройку значения
            description = "Product deactivated" // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров
    @ApiResponse( // применяет аннотацию @ApiResponse к следующему элементу
            responseCode = "404", // выполняет присваивание или настройку значения
            description = "Product not found", // выполняет присваивание или настройку значения
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)) // выполняет присваивание или настройку значения
    ) // продолжает вызов метода или объявление параметров

    @DeleteMapping("/{id}") // применяет аннотацию @DeleteMapping к следующему элементу
    public ResponseEntity<Void> deactivateProduct( // объявляет поле, метод или вложенный элемент класса
            @Parameter(description = "Product id", example = "1") // применяет аннотацию @Parameter к следующему элементу
            @PathVariable // применяет аннотацию @PathVariable к следующему элементу
            @Positive(message = "Product id must be positive") // применяет аннотацию @Positive к следующему элементу
            Long id // содержит часть объявления или выражения Java-кода
    ) { // открывает область видимости элемента
        productService.deactivateProduct(id); // выполняет инструкцию и завершает ее точкой с запятой
        return ResponseEntity.noContent().build(); // возвращает результат из метода
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
