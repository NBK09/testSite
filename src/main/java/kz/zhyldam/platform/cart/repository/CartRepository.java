package kz.zhyldam.platform.cart.repository;

import kz.zhyldam.platform.cart.model.Cart;
import kz.zhyldam.platform.users.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {

    Optional<Cart> findByAppUser(AppUser appUser);
}