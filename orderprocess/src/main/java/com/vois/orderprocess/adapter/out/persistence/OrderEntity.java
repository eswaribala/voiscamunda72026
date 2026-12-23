package com.vois.orderprocess.adapter.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "orders")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderEntity {
    @Id
    @Column(name="order_id")
    long orderId;
    @Column(name="customer_id",length=50)
    String customerId;
    @Column(name="customer_name",length=100)
    String customerName;
    @Column(name="product_id",length=50)
    String productId;
    @Column(name="product_name",length=100)
    String productName;
    @Column(name="price")
    double price;
    @Column(name="quantity")
    int quantity;
    @Column(name="status",length=20)
    String status;
}
