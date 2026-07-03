package kz.zhyldam.platform.product; // объявляет пакет, в котором находится этот Java-файл

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * ProductRepository — интерфейс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public interface ProductRepository extends JpaRepository<Product, Long> { // объявляет интерфейс и открывает его область ответственности

    List<Product> findAllByActiveTrue(); // создает локальную переменную и присваивает ей значение
} // закрывает текущий блок кода
