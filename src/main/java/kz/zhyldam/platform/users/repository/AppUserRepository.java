package kz.zhyldam.platform.users.repository; // объявляет пакет, в котором находится этот Java-файл

import kz.zhyldam.platform.users.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * AppUserRepository — интерфейс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public interface AppUserRepository extends JpaRepository<AppUser, Long> { // объявляет интерфейс и открывает его область ответственности

    Optional<AppUser> findByEmail(String email); // выполняет инструкцию и завершает ее точкой с запятой

    boolean existsByEmail(String email); // выполняет инструкцию и завершает ее точкой с запятой
} // закрывает текущий блок кода
