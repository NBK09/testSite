package kz.zhyldam.platform.order.model; // объявляет пакет, в котором находится этот Java-файл

import jakarta.persistence.*;
import kz.zhyldam.platform.product.Product;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity // применяет аннотацию @Entity к следующему элементу
@Getter // применяет аннотацию @Getter к следующему элементу
@NoArgsConstructor(access = AccessLevel.PROTECTED) // применяет аннотацию @NoArgsConstructor к следующему элементу
@Table(name = "order_items") // применяет аннотацию @Table к следующему элементу
/**
 * OrderItem — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class OrderItem { // объявляет класс и открывает его область ответственности

    @Id // применяет аннотацию @Id к следующему элементу
    @GeneratedValue(strategy = GenerationType.IDENTITY) // применяет аннотацию @GeneratedValue к следующему элементу
    private Long id; // объявляет поле, метод или вложенный элемент класса

    @ManyToOne(fetch = FetchType.LAZY) // применяет аннотацию @ManyToOne к следующему элементу
    @JoinColumn(name = "order_id", nullable = false, unique = true) // применяет аннотацию @JoinColumn к следующему элементу
    private Order order; // объявляет поле, метод или вложенный элемент класса

    @ManyToOne(fetch = FetchType.LAZY) // применяет аннотацию @ManyToOne к следующему элементу
    @JoinColumn(name = "product_id", nullable = false) // применяет аннотацию @JoinColumn к следующему элементу
    private Product product; // объявляет поле, метод или вложенный элемент класса



    public void setId(Long id) { // открывает тело метода, конструктора или управляющего блока
        this.id = id; // выполняет присваивание или настройку значения
    } // закрывает текущий блок кода


    /**
     * id
     * order
     * productId
     * productName
     * brand
     * priceAtPurchase
     * quantity
     * totalPrice
     */
} // закрывает текущий блок кода
