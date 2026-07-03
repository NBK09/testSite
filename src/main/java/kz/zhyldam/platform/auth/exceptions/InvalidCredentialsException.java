package kz.zhyldam.platform.auth.exceptions; // объявляет пакет, в котором находится этот Java-файл

/**
 * InvalidCredentialsException — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class InvalidCredentialsException extends RuntimeException { // объявляет класс и открывает его область ответственности

    public InvalidCredentialsException() { // открывает тело метода, конструктора или управляющего блока
        super("Invalid email or password"); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
