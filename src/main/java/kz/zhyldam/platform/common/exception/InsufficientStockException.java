package kz.zhyldam.platform.common.exception;

public class InsufficientStockException extends RuntimeException {

    public InsufficientStockException(Long productId, Integer requestedQuantity, Integer availableQuantity) {
        super("Product with id " + productId +
                " has insufficient stock. Requested: " + requestedQuantity +
                ", available: " + availableQuantity);
    }
}