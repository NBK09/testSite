package kz.zhyldam.platform.cart.repository;

import kz.zhyldam.platform.cart.model.Cart;
import kz.zhyldam.platform.cart.model.CartItem;
import kz.zhyldam.platform.product.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    Optional<CartItem> findByCartAndProduct(Cart cart, Product product);

    void deleteByCartAndProduct(Cart cart, Product product);
}