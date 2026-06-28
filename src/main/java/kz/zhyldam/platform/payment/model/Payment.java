package kz.zhyldam.platform.payment.model;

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

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue()
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    private Order order;

    @Column(nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentMethod method;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentProviderType provider;

    @Column(nullable = false)
    private String providerPaymentId;

    @Column(nullable = false)
    private String paymentUrl;

    private String failureReason;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    LocalDateTime createdAt;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    LocalDateTime updateAt;

    public Payment(
            Order order,
            BigDecimal amount,
            PaymentMethod method,
            PaymentProviderType provider
    ) {
        this.order = order;
        this.amount = amount;
        this.method = method;
        this.provider = provider;
    }

    public PaymentStatus markPending(){
        return status = PENDING;
    }

    public PaymentStatus markSucceeded(){
     return status = SUCCEEDED;
    }

    public PaymentStatus markFailed(){
        return status = FAILED;
    }
}
