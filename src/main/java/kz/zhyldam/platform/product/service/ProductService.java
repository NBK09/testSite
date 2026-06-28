package kz.zhyldam.platform.product.service;


import kz.zhyldam.platform.common.exception.ProductNotFoundException;
import kz.zhyldam.platform.product.DTO.ProductCreateRequest;
import kz.zhyldam.platform.product.DTO.ProductResponse;
import kz.zhyldam.platform.product.DTO.ProductUpdateRequest;
import kz.zhyldam.platform.product.Product;
import kz.zhyldam.platform.product.ProductRepository;
import kz.zhyldam.platform.product.mappers.ProductMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductService(
            ProductRepository productRepository,
            ProductMapper productMapper
    ) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    public List<ProductResponse> getAllActiveProducts() {
        return productRepository.findAllByActiveTrue()
                .stream()
                .map(productMapper::toResponse)
                .toList();
    }

    public ProductResponse getProductById(Long id) {
        Product product = getProductOrThrow(id);
        return productMapper.toResponse(product);
    }

    @Transactional
    public ProductResponse createProduct(ProductCreateRequest request) {
        Product product = productMapper.toEntity(request);

        Product savedProduct = productRepository.save(product);

        return productMapper.toResponse(savedProduct);
    }

    @Transactional
    public ProductResponse updateProduct(Long id, ProductUpdateRequest request) {
        Product product = getProductOrThrow(id);

        product.update(
                request.name(),
                request.description(),
                request.price(),
                request.stockQuantity(),
                request.brand(),
                request.category()
        );

        return productMapper.toResponse(product);
    }

    @Transactional
    public void deactivateProduct(Long id) {
        Product product = getProductOrThrow(id);
        product.deactivate();
    }

    private Product getProductOrThrow(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }}