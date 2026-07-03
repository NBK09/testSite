package kz.zhyldam.platform.common.exception; // объявляет пакет, в котором находится этот Java-файл

/**
 * ProductNotAvailableException — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class ProductNotAvailableException extends RuntimeException { // объявляет класс и открывает его область ответственности

    public ProductNotAvailableException(Long productId) { // открывает тело метода, конструктора или управляющего блока
        super("Product with id " + productId + " is not available"); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
