package kz.zhyldam.platform.common.exception; // объявляет пакет, в котором находится этот Java-файл

/**
 * UserNotFoundException — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class UserNotFoundException extends RuntimeException { // объявляет класс и открывает его область ответственности

    public UserNotFoundException(String email) { // открывает тело метода, конструктора или управляющего блока
        super("User with email " + email + " not found"); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
