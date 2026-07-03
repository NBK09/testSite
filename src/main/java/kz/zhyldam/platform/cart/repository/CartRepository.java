package kz.zhyldam.platform.cart.repository; // объявляет пакет, в котором находится этот Java-файл

import kz.zhyldam.platform.cart.model.Cart;
import kz.zhyldam.platform.users.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * CartRepository — интерфейс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public interface CartRepository extends JpaRepository<Cart, Long> { // объявляет интерфейс и открывает его область ответственности

    Optional<Cart> findByAppUser(AppUser appUser); // выполняет инструкцию и завершает ее точкой с запятой
} // закрывает текущий блок кода
