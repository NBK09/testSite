package kz.zhyldam.platform.common.exception; // объявляет пакет, в котором находится этот Java-файл

/**
 * ProductNotFoundException — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class ProductNotFoundException extends RuntimeException{ // объявляет класс и открывает его область ответственности

    public ProductNotFoundException(Long productId){ // открывает тело метода, конструктора или управляющего блока
        super("Product with id " + productId + " not found"); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
