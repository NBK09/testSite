package kz.zhyldam.platform.common.exception; // объявляет пакет, в котором находится этот Java-файл

/**
 * InsufficientStockException — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class InsufficientStockException extends RuntimeException { // объявляет класс и открывает его область ответственности

    public InsufficientStockException(Long productId, Integer requestedQuantity, Integer availableQuantity) { // открывает тело метода, конструктора или управляющего блока
        super("Product with id " + productId + // содержит часть объявления или выражения Java-кода
                " has insufficient stock. Requested: " + requestedQuantity + // содержит часть объявления или выражения Java-кода
                ", available: " + availableQuantity); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
