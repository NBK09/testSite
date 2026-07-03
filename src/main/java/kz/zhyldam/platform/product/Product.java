package kz.zhyldam.platform.product; // объявляет пакет, в котором находится этот Java-файл

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity // применяет аннотацию @Entity к следующему элементу
@Getter // применяет аннотацию @Getter к следующему элементу
@NoArgsConstructor(access = AccessLevel.PROTECTED) // применяет аннотацию @NoArgsConstructor к следующему элементу
@Table(name = "products") // применяет аннотацию @Table к следующему элементу
/**
 * Product — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class Product { // объявляет класс и открывает его область ответственности

    @Id // применяет аннотацию @Id к следующему элементу
    @GeneratedValue(strategy = GenerationType.IDENTITY) // применяет аннотацию @GeneratedValue к следующему элементу
    private Long id; // объявляет поле, метод или вложенный элемент класса

    @Column(nullable = false) // применяет аннотацию @Column к следующему элементу
    private String name; // объявляет поле, метод или вложенный элемент класса

    @Column(length = 2000) // применяет аннотацию @Column к следующему элементу
    private String description; // объявляет поле, метод или вложенный элемент класса

    @Column(nullable = false, precision = 12, scale = 2) // применяет аннотацию @Column к следующему элементу
    private BigDecimal price; // объявляет поле, метод или вложенный элемент класса

    @Column(nullable = false) // применяет аннотацию @Column к следующему элементу
    private Integer stockQuantity; // объявляет поле, метод или вложенный элемент класса

    @Column(nullable = false) // применяет аннотацию @Column к следующему элементу
    private String brand; // объявляет поле, метод или вложенный элемент класса

    @Enumerated(EnumType.STRING) // применяет аннотацию @Enumerated к следующему элементу
    @Column(nullable = false) // применяет аннотацию @Column к следующему элементу
    private ProductCategory category; // объявляет поле, метод или вложенный элемент класса

    @Column(nullable = false) // применяет аннотацию @Column к следующему элементу
    private Boolean active = true; // объявляет поле, метод или вложенный элемент класса

    @CreationTimestamp // применяет аннотацию @CreationTimestamp к следующему элементу
    @Column(nullable = false, updatable = false) // применяет аннотацию @Column к следующему элементу
    private LocalDateTime createdAt; // объявляет поле, метод или вложенный элемент класса

    @UpdateTimestamp // применяет аннотацию @UpdateTimestamp к следующему элементу
    @Column(nullable = false) // применяет аннотацию @Column к следующему элементу
    private LocalDateTime updatedAt; // объявляет поле, метод или вложенный элемент класса

    public Product( // объявляет поле, метод или вложенный элемент класса
            String name, // задает очередной аргумент или элемент списка
            String description, // задает очередной аргумент или элемент списка
            BigDecimal price, // задает очередной аргумент или элемент списка
            Integer stockQuantity, // задает очередной аргумент или элемент списка
            String brand, // задает очередной аргумент или элемент списка
            ProductCategory category // содержит часть объявления или выражения Java-кода
    ) { // открывает область видимости элемента
        this.name = name; // выполняет присваивание или настройку значения
        this.description = description; // выполняет присваивание или настройку значения
        this.price = price; // выполняет присваивание или настройку значения
        this.stockQuantity = stockQuantity; // выполняет присваивание или настройку значения
        this.brand = brand; // выполняет присваивание или настройку значения
        this.category = category; // выполняет присваивание или настройку значения
        this.active = true; // выполняет присваивание или настройку значения
    } // закрывает текущий блок кода

    public void update( // объявляет поле, метод или вложенный элемент класса
            String name, // задает очередной аргумент или элемент списка
            String description, // задает очередной аргумент или элемент списка
            BigDecimal price, // задает очередной аргумент или элемент списка
            Integer stockQuantity, // задает очередной аргумент или элемент списка
            String brand, // задает очередной аргумент или элемент списка
            ProductCategory category // содержит часть объявления или выражения Java-кода
    ) { // открывает область видимости элемента
        this.name = name; // выполняет присваивание или настройку значения
        this.description = description; // выполняет присваивание или настройку значения
        this.price = price; // выполняет присваивание или настройку значения
        this.stockQuantity = stockQuantity; // выполняет присваивание или настройку значения
        this.brand = brand; // выполняет присваивание или настройку значения
        this.category = category; // выполняет присваивание или настройку значения
    } // закрывает текущий блок кода

    public void deactivate() { // открывает тело метода, конструктора или управляющего блока
        this.active = false; // выполняет присваивание или настройку значения
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
