package com.vois.orderprocess.adapter.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "payments")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentEntity {
    @Id
    @Column(name="payment_id")
    private long paymentId;
    @Column(name="order_id")
    private long orderId;
    @Column(name="amount")
    private double amount;
    @Column(name="payment_status")
    private boolean paymentStatus;
    @Column(name="refund_status")
    private boolean refundStatus;


}
