package kz.zhyldam.platform.common.exception;

public class CartItemNotFoundException extends RuntimeException {

    public CartItemNotFoundException(Long productId) {
        super("Cart item with product id " + productId + " not found");
    }
}