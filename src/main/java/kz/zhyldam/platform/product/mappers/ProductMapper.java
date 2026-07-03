package kz.zhyldam.platform.product.mappers; // объявляет пакет, в котором находится этот Java-файл

import kz.zhyldam.platform.product.DTO.ProductCreateRequest;
import kz.zhyldam.platform.product.DTO.ProductResponse;
import kz.zhyldam.platform.product.Product;
import org.springframework.stereotype.Component;

@Component // применяет аннотацию @Component к следующему элементу
/**
 * ProductMapper — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class ProductMapper { // объявляет класс и открывает его область ответственности

    public Product toEntity(ProductCreateRequest request){ // открывает тело метода, конструктора или управляющего блока
        return new  Product(request.name(), // возвращает результат из метода
                request.description(), // задает очередной аргумент или элемент списка
                request.price(), // задает очередной аргумент или элемент списка
                request.stockQuantity(), // задает очередной аргумент или элемент списка
                request.brand(), // задает очередной аргумент или элемент списка
                request.category()); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

    public ProductResponse toResponse(Product product){ // открывает тело метода, конструктора или управляющего блока
        return new ProductResponse( // возвращает результат из метода
                product.getId(), // задает очередной аргумент или элемент списка
                product.getName(), // задает очередной аргумент или элемент списка
                product.getDescription(), // задает очередной аргумент или элемент списка
                product.getPrice(), // задает очередной аргумент или элемент списка
                product.getStockQuantity(), // задает очередной аргумент или элемент списка
                product.getBrand(), // задает очередной аргумент или элемент списка
                product.getCategory(), // задает очередной аргумент или элемент списка
                product.getActive(), // задает очередной аргумент или элемент списка
                product.getCreatedAt(), // задает очередной аргумент или элемент списка
                product.getCreatedAt() // продолжает вызов метода или объявление параметров
        ); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
