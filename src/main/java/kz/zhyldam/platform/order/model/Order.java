package kz.zhyldam.platform.order.model;

import jakarta.persistence.*;
import kz.zhyldam.platform.order.enums.StatusOrder;
import kz.zhyldam.platform.payment.model.Payment;
import kz.zhyldam.platform.users.model.AppUser;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private AppUser appUser;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<OrderItem> items = new HashSet<>();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusOrder status;

    @Column(nullable = false)
    private BigDecimal totalPrice;

    @OneToOne(fetch = FetchType.LAZY)
    private Payment payments;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    public Order(AppUser appUser, BigDecimal totalPrice) {
        this.appUser = appUser;
        this.totalPrice = totalPrice;
        status = StatusOrder.CREATED;
    }

    public void addItem(OrderItem item){
        items.add(item);
    }
    // assignPayment(Payment payment)
    // markPaid()
    // markPaymentFailed()
}
