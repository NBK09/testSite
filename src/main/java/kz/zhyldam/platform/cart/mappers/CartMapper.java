package kz.zhyldam.platform.cart.mappers; // объявляет пакет, в котором находится этот Java-файл

import kz.zhyldam.platform.cart.DTO.CartItemResponse;
import kz.zhyldam.platform.cart.DTO.CartResponse;
import kz.zhyldam.platform.cart.model.Cart;
import kz.zhyldam.platform.cart.model.CartItem;
import kz.zhyldam.platform.product.Product;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component // применяет аннотацию @Component к следующему элементу
/**
 * CartMapper — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class CartMapper { // объявляет класс и открывает его область ответственности

    public CartResponse toResponse(Cart cart) { // открывает тело метода, конструктора или управляющего блока
        List<CartItemResponse> items = cart.getItems() // создает локальную переменную и присваивает ей значение
                .stream() // продолжает вызов метода или объявление параметров
                .map(this::toItemResponse) // продолжает вызов метода или объявление параметров
                .toList(); // выполняет инструкцию и завершает ее точкой с запятой

        BigDecimal totalPrice = items.stream() // создает локальную переменную и присваивает ей значение
                .map(CartItemResponse::totalPrice) // продолжает вызов метода или объявление параметров
                .reduce(BigDecimal.ZERO, BigDecimal::add); // выполняет инструкцию и завершает ее точкой с запятой

        return new CartResponse( // возвращает результат из метода
                cart.getId(), // задает очередной аргумент или элемент списка
                items, // задает очередной аргумент или элемент списка
                totalPrice // содержит часть объявления или выражения Java-кода
        ); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

    private CartItemResponse toItemResponse(CartItem cartItem) { // открывает тело метода, конструктора или управляющего блока
        Product product = cartItem.getProduct(); // создает локальную переменную и присваивает ей значение

        BigDecimal itemTotalPrice = product.getPrice() // создает локальную переменную и присваивает ей значение
                .multiply(BigDecimal.valueOf(cartItem.getQuantity())); // выполняет инструкцию и завершает ее точкой с запятой

        return new CartItemResponse( // возвращает результат из метода
                product.getId(), // задает очередной аргумент или элемент списка
                product.getName(), // задает очередной аргумент или элемент списка
                product.getBrand(), // задает очередной аргумент или элемент списка
                product.getPrice(), // задает очередной аргумент или элемент списка
                cartItem.getQuantity(), // задает очередной аргумент или элемент списка
                itemTotalPrice // содержит часть объявления или выражения Java-кода
        ); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
