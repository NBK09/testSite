package kz.zhyldam.platform.cart.model; // объявляет пакет, в котором находится этот Java-файл

import jakarta.persistence.*;
import kz.zhyldam.platform.users.model.AppUser;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity // применяет аннотацию @Entity к следующему элементу
@Getter // применяет аннотацию @Getter к следующему элементу
@NoArgsConstructor(access = AccessLevel.PROTECTED) // применяет аннотацию @NoArgsConstructor к следующему элементу
@Table(name = "carts") // применяет аннотацию @Table к следующему элементу
/**
 * Cart — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class Cart { // объявляет класс и открывает его область ответственности

    @Id // применяет аннотацию @Id к следующему элементу
    @GeneratedValue(strategy = GenerationType.IDENTITY) // применяет аннотацию @GeneratedValue к следующему элементу
    private Long id; // объявляет поле, метод или вложенный элемент класса

    @OneToOne(fetch = FetchType.LAZY) // применяет аннотацию @OneToOne к следующему элементу
    @JoinColumn(name = "user_id", nullable = false, unique = true) // применяет аннотацию @JoinColumn к следующему элементу
    private AppUser appUser; // объявляет поле, метод или вложенный элемент класса

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true) // применяет аннотацию @OneToMany к следующему элементу
    private Set<CartItem> items = new HashSet<>(); // объявляет метод или конструктор с указанными параметрами

    @CreationTimestamp // применяет аннотацию @CreationTimestamp к следующему элементу
    @Column(nullable = false, updatable = false) // применяет аннотацию @Column к следующему элементу
    private LocalDateTime createdAt; // объявляет поле, метод или вложенный элемент класса

    @UpdateTimestamp // применяет аннотацию @UpdateTimestamp к следующему элементу
    @Column(nullable = false) // применяет аннотацию @Column к следующему элементу
    private LocalDateTime updatedAt; // объявляет поле, метод или вложенный элемент класса

    public Cart(AppUser appUser) { // открывает тело метода, конструктора или управляющего блока
        this.appUser = appUser; // выполняет присваивание или настройку значения
    } // закрывает текущий блок кода

    public void addItem(CartItem item) { // открывает тело метода, конструктора или управляющего блока
        items.add(item); // выполняет инструкцию и завершает ее точкой с запятой
        item.assignCart(this); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

    public void removeItem(CartItem item) { // открывает тело метода, конструктора или управляющего блока
        items.remove(item); // выполняет инструкцию и завершает ее точкой с запятой
        item.assignCart(null); // выполняет инструкцию и завершает ее точкой с запятой
    } // закрывает текущий блок кода

} // закрывает текущий блок кода
