package kz.zhyldam.platform.cart.repository; // объявляет пакет, в котором находится этот Java-файл

import kz.zhyldam.platform.cart.model.Cart;
import kz.zhyldam.platform.cart.model.CartItem;
import kz.zhyldam.platform.product.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * CartItemRepository — интерфейс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public interface CartItemRepository extends JpaRepository<CartItem, Long> { // объявляет интерфейс и открывает его область ответственности

    Optional<CartItem> findByCartAndProduct(Cart cart, Product product); // выполняет инструкцию и завершает ее точкой с запятой

    void deleteByCartAndProduct(Cart cart, Product product); // выполняет инструкцию и завершает ее точкой с запятой
} // закрывает текущий блок кода
