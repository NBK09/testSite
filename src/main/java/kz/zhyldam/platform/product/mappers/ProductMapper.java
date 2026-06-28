package kz.zhyldam.platform.product.mappers;

import kz.zhyldam.platform.product.DTO.ProductCreateRequest;
import kz.zhyldam.platform.product.DTO.ProductResponse;
import kz.zhyldam.platform.product.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductCreateRequest request){
        return new  Product(request.name(),
                request.description(),
                request.price(),
                request.stockQuantity(),
                request.brand(),
                request.category());
    }

    public ProductResponse toResponse(Product product){
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStockQuantity(),
                product.getBrand(),
                product.getCategory(),
                product.getActive(),
                product.getCreatedAt(),
                product.getCreatedAt()
        );
    }
}
