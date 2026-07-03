package kz.zhyldam.platform.users.model; // объявляет пакет, в котором находится этот Java-файл

import jakarta.persistence.*;
import kz.zhyldam.platform.users.Role;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity // применяет аннотацию @Entity к следующему элементу
@Getter // применяет аннотацию @Getter к следующему элементу
@Table( // применяет аннотацию @Table к следующему элементу
        name = "app_users", // выполняет присваивание или настройку значения
        indexes = { // открывает область видимости элемента
                @Index(name = "idx_app_users_email", columnList = "email") // применяет аннотацию @Index к следующему элементу
        } // закрывает текущий блок кода
) // продолжает вызов метода или объявление параметров
/**
 * AppUser — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class AppUser { // объявляет класс и открывает его область ответственности

    @Id // применяет аннотацию @Id к следующему элементу
    @GeneratedValue(strategy = GenerationType.IDENTITY) // применяет аннотацию @GeneratedValue к следующему элементу
    private Long id; // объявляет поле, метод или вложенный элемент класса

    @Column(nullable = false, unique = true, length = 320) // применяет аннотацию @Column к следующему элементу
    private String email; // объявляет поле, метод или вложенный элемент класса

    @Column(nullable = false) // применяет аннотацию @Column к следующему элементу
    private String passwordHash; // объявляет поле, метод или вложенный элемент класса

    @Enumerated(EnumType.STRING) // применяет аннотацию @Enumerated к следующему элементу
    @Column(nullable = false) // применяет аннотацию @Column к следующему элементу
    private Role role; // объявляет поле, метод или вложенный элемент класса

    @Column(nullable = false) // применяет аннотацию @Column к следующему элементу
    private Boolean active = true; // объявляет поле, метод или вложенный элемент класса

    @CreationTimestamp // применяет аннотацию @CreationTimestamp к следующему элементу
    @Column(nullable = false, updatable = false) // применяет аннотацию @Column к следующему элементу
    private LocalDateTime createdAt; // объявляет поле, метод или вложенный элемент класса

    @UpdateTimestamp // применяет аннотацию @UpdateTimestamp к следующему элементу
    @Column(nullable = false) // применяет аннотацию @Column к следующему элементу
    private LocalDateTime updatedAt; // объявляет поле, метод или вложенный элемент класса

    protected AppUser() { // открывает тело метода, конструктора или управляющего блока
    } // закрывает текущий блок кода

    public AppUser(String email, String passwordHash, Role role) { // открывает тело метода, конструктора или управляющего блока
        this.email = email; // выполняет присваивание или настройку значения
        this.passwordHash = passwordHash; // выполняет присваивание или настройку значения
        this.role = role; // выполняет присваивание или настройку значения
        this.active = true; // выполняет присваивание или настройку значения
    } // закрывает текущий блок кода

    public boolean isAdmin() { // открывает тело метода, конструктора или управляющего блока
        return role == Role.ADMIN; // возвращает результат из метода
    } // закрывает текущий блок кода

    public boolean isActive() { // открывает тело метода, конструктора или управляющего блока
        return Boolean.TRUE.equals(active); // возвращает результат из метода
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
