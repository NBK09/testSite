package kz.zhyldam.platform.common.exception; // объявляет пакет, в котором находится этот Java-файл

/**
 * CartItemNotFoundException — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class CartItemNotFoundException extends RuntimeException { // объявляет класс и открывает его область ответственности

    public CartItemNotFoundException(Long productId) { // открывает тело метода, конструктора или управляющего блока
        super("Cart item with product id " + productId + " not found"); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
