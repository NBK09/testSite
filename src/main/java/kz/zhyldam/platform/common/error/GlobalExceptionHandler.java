package kz.zhyldam.platform.common.error; // объявляет пакет, в котором находится этот Java-файл

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import kz.zhyldam.platform.auth.exceptions.EmailAlreadyExistsException;
import kz.zhyldam.platform.auth.exceptions.InvalidCredentialsException;
import kz.zhyldam.platform.common.exception.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice // применяет аннотацию @RestControllerAdvice к следующему элементу
/**
 * GlobalExceptionHandler — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class GlobalExceptionHandler { // объявляет класс и открывает его область ответственности

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class); // объявляет метод или конструктор с указанными параметрами


    @ExceptionHandler(ProductNotFoundException.class) // применяет аннотацию @ExceptionHandler к следующему элементу
    public ResponseEntity<ErrorResponse> handleProductNotFound( // объявляет поле, метод или вложенный элемент класса
            ProductNotFoundException exception, // задает очередной аргумент или элемент списка
            HttpServletRequest request // содержит часть объявления или выражения Java-кода
    ) { // открывает область видимости элемента
        ErrorResponse response = ErrorResponse.of( // создает локальную переменную и присваивает ей значение
                "PRODUCT_NOT_FOUND", // задает очередной аргумент или элемент списка
                exception.getMessage(), // задает очередной аргумент или элемент списка
                request.getRequestURI() // продолжает вызов метода или объявление параметров
        ); // выполняет инструкцию и завершает ее точкой с запятой

        return ResponseEntity // возвращает результат из метода
                .status(HttpStatus.NOT_FOUND) // продолжает вызов метода или объявление параметров
                .body(response); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

    @ExceptionHandler(MethodArgumentNotValidException.class) // применяет аннотацию @ExceptionHandler к следующему элементу
    public ResponseEntity<ErrorResponse> handleValidationError( // объявляет поле, метод или вложенный элемент класса
            MethodArgumentNotValidException exception, // задает очередной аргумент или элемент списка
            HttpServletRequest request // содержит часть объявления или выражения Java-кода
    ) { // открывает область видимости элемента
        List<FieldErrorResponse> fieldErrors = exception.getBindingResult() // создает локальную переменную и присваивает ей значение
                .getFieldErrors() // продолжает вызов метода или объявление параметров
                .stream() // продолжает вызов метода или объявление параметров
                .map(error -> new FieldErrorResponse( // содержит часть объявления или выражения Java-кода
                        error.getField(), // задает очередной аргумент или элемент списка
                        error.getDefaultMessage(), // задает очередной аргумент или элемент списка
                        error.getRejectedValue() // продолжает вызов метода или объявление параметров
                )) // продолжает вызов метода или объявление параметров
                .toList(); // выполняет инструкцию и завершает ее точкой с запятой

        ErrorResponse response = ErrorResponse.validation( // создает локальную переменную и присваивает ей значение
                "Request validation failed", // задает очередной аргумент или элемент списка
                request.getRequestURI(), // задает очередной аргумент или элемент списка
                fieldErrors // содержит часть объявления или выражения Java-кода
        ); // выполняет инструкцию и завершает ее точкой с запятой

        return ResponseEntity // возвращает результат из метода
                .status(HttpStatus.BAD_REQUEST) // продолжает вызов метода или объявление параметров
                .body(response); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

    @ExceptionHandler(ConstraintViolationException.class) // применяет аннотацию @ExceptionHandler к следующему элементу
    public ResponseEntity<ErrorResponse> handleConstraintViolation( // объявляет поле, метод или вложенный элемент класса
            ConstraintViolationException exception, // задает очередной аргумент или элемент списка
            HttpServletRequest request // содержит часть объявления или выражения Java-кода
    ) { // открывает область видимости элемента
        List<FieldErrorResponse> fieldErrors = exception.getConstraintViolations() // создает локальную переменную и присваивает ей значение
                .stream() // продолжает вызов метода или объявление параметров
                .map(violation -> new FieldErrorResponse( // содержит часть объявления или выражения Java-кода
                        violation.getPropertyPath().toString(), // задает очередной аргумент или элемент списка
                        violation.getMessage(), // задает очередной аргумент или элемент списка
                        violation.getInvalidValue() // продолжает вызов метода или объявление параметров
                )) // продолжает вызов метода или объявление параметров
                .toList(); // выполняет инструкцию и завершает ее точкой с запятой

        ErrorResponse response = ErrorResponse.validation( // создает локальную переменную и присваивает ей значение
                "Request parameter validation failed", // задает очередной аргумент или элемент списка
                request.getRequestURI(), // задает очередной аргумент или элемент списка
                fieldErrors // содержит часть объявления или выражения Java-кода
        ); // выполняет инструкцию и завершает ее точкой с запятой

        return ResponseEntity // возвращает результат из метода
                .status(HttpStatus.BAD_REQUEST) // продолжает вызов метода или объявление параметров
                .body(response); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

    @ExceptionHandler(HttpMessageNotReadableException.class) // применяет аннотацию @ExceptionHandler к следующему элементу
    public ResponseEntity<ErrorResponse> handleInvalidJson( // объявляет поле, метод или вложенный элемент класса
            HttpMessageNotReadableException exception, // задает очередной аргумент или элемент списка
            HttpServletRequest request // содержит часть объявления или выражения Java-кода
    ) { // открывает область видимости элемента
        ErrorResponse response = ErrorResponse.of( // создает локальную переменную и присваивает ей значение
                "INVALID_JSON", // задает очередной аргумент или элемент списка
                "Request body is invalid or malformed", // задает очередной аргумент или элемент списка
                request.getRequestURI() // продолжает вызов метода или объявление параметров
        ); // выполняет инструкцию и завершает ее точкой с запятой

        return ResponseEntity // возвращает результат из метода
                .status(HttpStatus.BAD_REQUEST) // продолжает вызов метода или объявление параметров
                .body(response); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

    @ExceptionHandler(Exception.class) // применяет аннотацию @ExceptionHandler к следующему элементу
    public ResponseEntity<ErrorResponse> handleUnexpectedError( // объявляет поле, метод или вложенный элемент класса
            Exception exception, // задает очередной аргумент или элемент списка
            HttpServletRequest request // содержит часть объявления или выражения Java-кода
    ) { // открывает область видимости элемента
        log.error("Unexpected error on path: {}", request.getRequestURI(), exception); // выполняет инструкцию и завершает ее точкой с запятой

        ErrorResponse response = ErrorResponse.of( // создает локальную переменную и присваивает ей значение
                "INTERNAL_SERVER_ERROR", // задает очередной аргумент или элемент списка
                "Unexpected server error", // задает очередной аргумент или элемент списка
                request.getRequestURI() // продолжает вызов метода или объявление параметров
        ); // выполняет инструкцию и завершает ее точкой с запятой

        return ResponseEntity // возвращает результат из метода
                .status(HttpStatus.INTERNAL_SERVER_ERROR) // продолжает вызов метода или объявление параметров
                .body(response); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

    @ExceptionHandler(EmailAlreadyExistsException.class) // применяет аннотацию @ExceptionHandler к следующему элементу
    public ResponseEntity<ErrorResponse> handleEmailAlreadyExists( // объявляет поле, метод или вложенный элемент класса
            EmailAlreadyExistsException exception, // задает очередной аргумент или элемент списка
            HttpServletRequest request // содержит часть объявления или выражения Java-кода
    ) { // открывает область видимости элемента
        ErrorResponse response = ErrorResponse.of( // создает локальную переменную и присваивает ей значение
                "EMAIL_ALREADY_EXISTS", // задает очередной аргумент или элемент списка
                exception.getMessage(), // задает очередной аргумент или элемент списка
                request.getRequestURI() // продолжает вызов метода или объявление параметров
        ); // выполняет инструкцию и завершает ее точкой с запятой

        return ResponseEntity // возвращает результат из метода
                .status(HttpStatus.CONFLICT) // продолжает вызов метода или объявление параметров
                .body(response); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

    @ExceptionHandler(InvalidCredentialsException.class) // применяет аннотацию @ExceptionHandler к следующему элементу
    public ResponseEntity<ErrorResponse> handleInvalidCredentials( // объявляет поле, метод или вложенный элемент класса
            InvalidCredentialsException exception, // задает очередной аргумент или элемент списка
            HttpServletRequest request // содержит часть объявления или выражения Java-кода
    ) { // открывает область видимости элемента
        ErrorResponse response = ErrorResponse.of( // создает локальную переменную и присваивает ей значение
                "INVALID_CREDENTIALS", // задает очередной аргумент или элемент списка
                exception.getMessage(), // задает очередной аргумент или элемент списка
                request.getRequestURI() // продолжает вызов метода или объявление параметров
        ); // выполняет инструкцию и завершает ее точкой с запятой

        return ResponseEntity // возвращает результат из метода
                .status(HttpStatus.UNAUTHORIZED) // продолжает вызов метода или объявление параметров
                .body(response); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

    @ExceptionHandler(UserNotFoundException.class) // применяет аннотацию @ExceptionHandler к следующему элементу
    public ResponseEntity<ErrorResponse> userNotFoundException( // объявляет поле, метод или вложенный элемент класса
            UserNotFoundException exception, // задает очередной аргумент или элемент списка
            HttpServletRequest request // содержит часть объявления или выражения Java-кода
    ){ // открывает область видимости элемента
        log.error("Unexpected error on path: {}", request.getRequestURI(), exception); // выполняет инструкцию и завершает ее точкой с запятой

        ErrorResponse response = ErrorResponse.of( // создает локальную переменную и присваивает ей значение
                "USER_NOT_FOND_EXCEPTION", // задает очередной аргумент или элемент списка
                exception.getMessage(), // задает очередной аргумент или элемент списка
                request.getRequestURI() // продолжает вызов метода или объявление параметров
        ); // выполняет инструкцию и завершает ее точкой с запятой

        return ResponseEntity // возвращает результат из метода
                .status(HttpStatus.NOT_FOUND) // продолжает вызов метода или объявление параметров
                .body(response); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

    @ExceptionHandler(ProductNotAvailableException.class) // применяет аннотацию @ExceptionHandler к следующему элементу
    public ResponseEntity<ErrorResponse> handleProductNotAvailable( // объявляет поле, метод или вложенный элемент класса
            ProductNotAvailableException exception, // задает очередной аргумент или элемент списка
            HttpServletRequest request // содержит часть объявления или выражения Java-кода
    ) { // открывает область видимости элемента
        ErrorResponse response = ErrorResponse.of( // создает локальную переменную и присваивает ей значение
                "PRODUCT_NOT_AVAILABLE", // задает очередной аргумент или элемент списка
                exception.getMessage(), // задает очередной аргумент или элемент списка
                request.getRequestURI() // продолжает вызов метода или объявление параметров
        ); // выполняет инструкцию и завершает ее точкой с запятой

        return ResponseEntity // возвращает результат из метода
                .status(HttpStatus.BAD_REQUEST) // продолжает вызов метода или объявление параметров
                .body(response); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

    @ExceptionHandler(InsufficientStockException.class) // применяет аннотацию @ExceptionHandler к следующему элементу
    public ResponseEntity<ErrorResponse> handleInsufficientStock( // объявляет поле, метод или вложенный элемент класса
            InsufficientStockException exception, // задает очередной аргумент или элемент списка
            HttpServletRequest request // содержит часть объявления или выражения Java-кода
    ) { // открывает область видимости элемента
        ErrorResponse response = ErrorResponse.of( // создает локальную переменную и присваивает ей значение
                "INSUFFICIENT_STOCK", // задает очередной аргумент или элемент списка
                exception.getMessage(), // задает очередной аргумент или элемент списка
                request.getRequestURI() // продолжает вызов метода или объявление параметров
        ); // выполняет инструкцию и завершает ее точкой с запятой

        return ResponseEntity // возвращает результат из метода
                .status(HttpStatus.BAD_REQUEST) // продолжает вызов метода или объявление параметров
                .body(response); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

    @ExceptionHandler(CartItemNotFoundException.class) // применяет аннотацию @ExceptionHandler к следующему элементу
    public ResponseEntity<ErrorResponse> handleCartItemNotFound( // объявляет поле, метод или вложенный элемент класса
            CartItemNotFoundException exception, // задает очередной аргумент или элемент списка
            HttpServletRequest request // содержит часть объявления или выражения Java-кода
    ) { // открывает область видимости элемента
        ErrorResponse response = ErrorResponse.of( // создает локальную переменную и присваивает ей значение
                "CART_ITEM_NOT_FOUND", // задает очередной аргумент или элемент списка
                exception.getMessage(), // задает очередной аргумент или элемент списка
                request.getRequestURI() // продолжает вызов метода или объявление параметров
        ); // выполняет инструкцию и завершает ее точкой с запятой

        return ResponseEntity // возвращает результат из метода
                .status(HttpStatus.NOT_FOUND) // продолжает вызов метода или объявление параметров
                .body(response); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
