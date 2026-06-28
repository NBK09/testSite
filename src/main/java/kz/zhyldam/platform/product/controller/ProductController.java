package kz.zhyldam.platform.product.controller;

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

@Validated
@RestController
@RequestMapping("/api/products")
@Tag(name = "Products", description = "Product management API")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @Operation(
            summary = "Get all active products",
            description = "Returns all products with active=true"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Active products found",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = ProductResponse.class)))
    )
    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllActiveProducts() {
        List<ProductResponse> products = productService.getAllActiveProducts();
        return ResponseEntity.ok(products);
    }

    @Operation(
            summary = "Get product by id",
            description = "Returns product by id if product exists"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Product found",
            content = @Content(schema = @Schema(implementation = ProductResponse.class))
    )
    @ApiResponse(
            responseCode = "404",
            description = "Product not found",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
    )
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(
            @Parameter(description = "Product id", example = "1")
            @PathVariable
            @Positive(message = "Product id must be positive")
            Long id
    ) {
        ProductResponse product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    @SecurityRequirement(name = OpenApiConfig.BEARER_AUTH)
    @Operation(
            summary = "Create product",
            description = "Creates a new product. Later this endpoint will be available only for ADMIN."
    )
    @ApiResponse(
            responseCode = "201",
            description = "Product created",
            content = @Content(schema = @Schema(implementation = ProductResponse.class))
    )
    @ApiResponse(
            responseCode = "400",
            description = "Validation error",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
    )
    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(
            @Valid @RequestBody ProductCreateRequest request
    ) {
        ProductResponse createdProduct = productService.createProduct(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdProduct.id())
                .toUri();

        return ResponseEntity
                .created(location)
                .body(createdProduct);
    }

    @SecurityRequirement(name = OpenApiConfig.BEARER_AUTH)
    @Operation(
            summary = "Update product",
            description = "Updates existing product by id. Later this endpoint will be available only for ADMIN."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Product updated",
            content = @Content(schema = @Schema(implementation = ProductResponse.class))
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
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(
            @Parameter(description = "Product id", example = "1")
            @PathVariable
            @Positive(message = "Product id must be positive")
            Long id,

            @Valid @RequestBody ProductUpdateRequest request
    ) {
        ProductResponse updatedProduct = productService.updateProduct(id, request);
        return ResponseEntity.ok(updatedProduct);
    }

    @SecurityRequirement(name = OpenApiConfig.BEARER_AUTH)
    @Operation(
            summary = "Deactivate product",
            description = "Soft deletes product by setting active=false. Later this endpoint will be available only for ADMIN."
    )
    @ApiResponse(
            responseCode = "204",
            description = "Product deactivated"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Product not found",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
    )

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deactivateProduct(
            @Parameter(description = "Product id", example = "1")
            @PathVariable
            @Positive(message = "Product id must be positive")
            Long id
    ) {
        productService.deactivateProduct(id);
        return ResponseEntity.noContent().build();
    }
}