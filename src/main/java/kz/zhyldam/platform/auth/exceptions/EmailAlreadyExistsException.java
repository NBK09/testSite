package kz.zhyldam.platform.auth.exceptions; // объявляет пакет, в котором находится этот Java-файл

/**
 * EmailAlreadyExistsException — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class EmailAlreadyExistsException extends RuntimeException { // объявляет класс и открывает его область ответственности

    public EmailAlreadyExistsException(String email) { // открывает тело метода, конструктора или управляющего блока
        super("User with email " + email + " already exists"); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
