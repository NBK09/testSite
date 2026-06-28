package kz.zhyldam.platform.cart.mappers;

import kz.zhyldam.platform.cart.DTO.CartItemResponse;
import kz.zhyldam.platform.cart.DTO.CartResponse;
import kz.zhyldam.platform.cart.model.Cart;
import kz.zhyldam.platform.cart.model.CartItem;
import kz.zhyldam.platform.product.Product;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class CartMapper {

    public CartResponse toResponse(Cart cart) {
        List<CartItemResponse> items = cart.getItems()
                .stream()
                .map(this::toItemResponse)
                .toList();

        BigDecimal totalPrice = items.stream()
                .map(CartItemResponse::totalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new CartResponse(
                cart.getId(),
                items,
                totalPrice
        );
    }

    private CartItemResponse toItemResponse(CartItem cartItem) {
        Product product = cartItem.getProduct();

        BigDecimal itemTotalPrice = product.getPrice()
                .multiply(BigDecimal.valueOf(cartItem.getQuantity()));

        return new CartItemResponse(
                product.getId(),
                product.getName(),
                product.getBrand(),
                product.getPrice(),
                cartItem.getQuantity(),
                itemTotalPrice
        );
    }
}