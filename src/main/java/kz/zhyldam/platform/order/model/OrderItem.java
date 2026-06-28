package kz.zhyldam.platform.order.model;

import jakarta.persistence.*;
import kz.zhyldam.platform.product.Product;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false, unique = true)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;



    public void setId(Long id) {
        this.id = id;
    }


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
}
