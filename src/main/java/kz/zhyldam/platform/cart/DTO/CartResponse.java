package kz.zhyldam.platform.cart.DTO; // объявляет пакет, в котором находится этот Java-файл

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.List;

@Schema(description = "Cart response") // применяет аннотацию @Schema к следующему элементу
/**
 * CartResponse — record-класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public record CartResponse( // объявляет record-класс и открывает его область ответственности

        @Schema(description = "Cart id", example = "1") // применяет аннотацию @Schema к следующему элементу
        Long cartId, // задает очередной аргумент или элемент списка

        @Schema(description = "Cart items") // применяет аннотацию @Schema к следующему элементу
        List<CartItemResponse> items, // создает локальную переменную и присваивает ей значение

        @Schema(description = "Total cart price", example = "1799.97") // применяет аннотацию @Schema к следующему элементу
        BigDecimal totalPrice // содержит часть объявления или выражения Java-кода
) { // открывает область видимости элемента
} // закрывает текущий блок кода
