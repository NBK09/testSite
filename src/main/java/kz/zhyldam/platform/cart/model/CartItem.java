package kz.zhyldam.platform.cart.model; // объявляет пакет, в котором находится этот Java-файл

import jakarta.persistence.*;
import kz.zhyldam.platform.product.Product;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity // применяет аннотацию @Entity к следующему элементу
@Getter // применяет аннотацию @Getter к следующему элементу
@NoArgsConstructor(access = AccessLevel.PROTECTED) // применяет аннотацию @NoArgsConstructor к следующему элементу
@Table( // применяет аннотацию @Table к следующему элементу
        name = "cart_items", // выполняет присваивание или настройку значения
        uniqueConstraints = { // открывает область видимости элемента
                @UniqueConstraint( // применяет аннотацию @UniqueConstraint к следующему элементу
                        name = "uk_cart_items_cart_product", // выполняет присваивание или настройку значения
                        columnNames = {"cart_id", "product_id"} // выполняет присваивание или настройку значения
                ) // продолжает вызов метода или объявление параметров
        } // закрывает текущий блок кода
) // продолжает вызов метода или объявление параметров
/**
 * CartItem — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class CartItem { // объявляет класс и открывает его область ответственности

    @Id // применяет аннотацию @Id к следующему элементу
    @GeneratedValue(strategy = GenerationType.IDENTITY) // применяет аннотацию @GeneratedValue к следующему элементу
    private Long id; // объявляет поле, метод или вложенный элемент класса

    @ManyToOne(fetch = FetchType.LAZY) // применяет аннотацию @ManyToOne к следующему элементу
    @JoinColumn(name = "cart_id", nullable = false) // применяет аннотацию @JoinColumn к следующему элементу
    private Cart cart; // объявляет поле, метод или вложенный элемент класса

    @ManyToOne(fetch = FetchType.LAZY) // применяет аннотацию @ManyToOne к следующему элементу
    @JoinColumn(name = "product_id", nullable = false) // применяет аннотацию @JoinColumn к следующему элементу
    private Product product; // объявляет поле, метод или вложенный элемент класса

    @Column(nullable = false) // применяет аннотацию @Column к следующему элементу
    private Integer quantity; // объявляет поле, метод или вложенный элемент класса

    @CreationTimestamp // применяет аннотацию @CreationTimestamp к следующему элементу
    @Column(nullable = false, updatable = false) // применяет аннотацию @Column к следующему элементу
    private LocalDateTime createdAt; // объявляет поле, метод или вложенный элемент класса

    @UpdateTimestamp // применяет аннотацию @UpdateTimestamp к следующему элементу
    @Column(nullable = false) // применяет аннотацию @Column к следующему элементу
    private LocalDateTime updatedAt; // объявляет поле, метод или вложенный элемент класса

    public CartItem(Product product, Integer quantity) { // открывает тело метода, конструктора или управляющего блока
        this.product = product; // выполняет присваивание или настройку значения
        this.quantity = quantity; // выполняет присваивание или настройку значения
    } // закрывает текущий блок кода

    public void changeQuantity(Integer quantity) { // открывает тело метода, конструктора или управляющего блока
        this.quantity = quantity; // выполняет присваивание или настройку значения
    } // закрывает текущий блок кода

    void assignCart(Cart cart) { // открывает тело метода, конструктора или управляющего блока
        this.cart = cart; // выполняет присваивание или настройку значения
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
