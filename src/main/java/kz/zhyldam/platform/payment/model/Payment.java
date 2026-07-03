package kz.zhyldam.platform.payment.model; // объявляет пакет, в котором находится этот Java-файл

import jakarta.persistence.*;
import kz.zhyldam.platform.order.model.Order;
import kz.zhyldam.platform.payment.enums.PaymentMethod;
import kz.zhyldam.platform.payment.enums.PaymentProviderType;
import kz.zhyldam.platform.payment.enums.PaymentStatus;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static kz.zhyldam.platform.payment.enums.PaymentStatus.*;

@Entity // применяет аннотацию @Entity к следующему элементу
@Getter // применяет аннотацию @Getter к следующему элементу
@NoArgsConstructor(access = AccessLevel.PROTECTED) // применяет аннотацию @NoArgsConstructor к следующему элементу
@Table(name = "payments") // применяет аннотацию @Table к следующему элементу
/**
 * Payment — класс, отвечающий за соответствующую часть бизнес-логики приложения.
 */
public class Payment { // объявляет класс и открывает его область ответственности

    @Id // применяет аннотацию @Id к следующему элементу
    @GeneratedValue() // применяет аннотацию @GeneratedValue к следующему элементу
    private Long id; // объявляет поле, метод или вложенный элемент класса

    @OneToOne(fetch = FetchType.LAZY) // применяет аннотацию @OneToOne к следующему элементу
    private Order order; // объявляет поле, метод или вложенный элемент класса

    @Column(nullable = false) // применяет аннотацию @Column к следующему элементу
    private BigDecimal amount; // объявляет поле, метод или вложенный элемент класса

    @Enumerated(EnumType.STRING) // применяет аннотацию @Enumerated к следующему элементу
    @Column(nullable = false) // применяет аннотацию @Column к следующему элементу
    private PaymentStatus status; // объявляет поле, метод или вложенный элемент класса

    @Enumerated(EnumType.STRING) // применяет аннотацию @Enumerated к следующему элементу
    @Column(nullable = false) // применяет аннотацию @Column к следующему элементу
    private PaymentMethod method; // объявляет поле, метод или вложенный элемент класса

    @Enumerated(EnumType.STRING) // применяет аннотацию @Enumerated к следующему элементу
    @Column(nullable = false) // применяет аннотацию @Column к следующему элементу
    private PaymentProviderType provider; // объявляет поле, метод или вложенный элемент класса

    @Column(nullable = false) // применяет аннотацию @Column к следующему элементу
    private String providerPaymentId; // объявляет поле, метод или вложенный элемент класса

    @Column(nullable = false) // применяет аннотацию @Column к следующему элементу
    private String paymentUrl; // объявляет поле, метод или вложенный элемент класса

    private String failureReason; // объявляет поле, метод или вложенный элемент класса

    @CreationTimestamp // применяет аннотацию @CreationTimestamp к следующему элементу
    @Column(nullable = false, updatable = false) // применяет аннотацию @Column к следующему элементу
    LocalDateTime createdAt; // выполняет инструкцию и завершает ее точкой с запятой

    @CreationTimestamp // применяет аннотацию @CreationTimestamp к следующему элементу
    @Column(nullable = false, updatable = false) // применяет аннотацию @Column к следующему элементу
    LocalDateTime updateAt; // выполняет инструкцию и завершает ее точкой с запятой

    public Payment( // объявляет поле, метод или вложенный элемент класса
            Order order, // задает очередной аргумент или элемент списка
            BigDecimal amount, // задает очередной аргумент или элемент списка
            PaymentMethod method, // задает очередной аргумент или элемент списка
            PaymentProviderType provider // содержит часть объявления или выражения Java-кода
    ) { // открывает область видимости элемента
        this.order = order; // выполняет присваивание или настройку значения
        this.amount = amount; // выполняет присваивание или настройку значения
        this.method = method; // выполняет присваивание или настройку значения
        this.provider = provider; // выполняет присваивание или настройку значения
    } // закрывает текущий блок кода

    public PaymentStatus markPending(){ // открывает тело метода, конструктора или управляющего блока
        return status = PENDING; // возвращает результат из метода
    } // закрывает текущий блок кода

    public PaymentStatus markSucceeded(){ // открывает тело метода, конструктора или управляющего блока
     return status = SUCCEEDED; // возвращает результат из метода
    } // закрывает текущий блок кода

    public PaymentStatus markFailed(){ // открывает тело метода, конструктора или управляющего блока
        return status = FAILED; // возвращает результат из метода
    } // закрывает текущий блок кода
} // закрывает текущий блок кода
