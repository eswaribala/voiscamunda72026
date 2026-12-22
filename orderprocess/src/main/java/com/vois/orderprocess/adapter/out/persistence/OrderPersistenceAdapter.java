package com.vois.orderprocess.adapter.out.persistence;

import com.vois.orderprocess.application.port.out.OrderRepositoryPort;
import com.vois.orderprocess.domain.model.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderPersistenceAdapter implements OrderRepositoryPort {
    private final OrderJpaRepository orderJpaRepository;
    public OrderPersistenceAdapter(OrderJpaRepository orderJpaRepository) {
        this.orderJpaRepository = orderJpaRepository;
    }
    @Override
    public Order saveOrder(Order order) {
        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setOrderId(order.orderId());
        orderEntity.setCustomerId(order.customerId());
        orderEntity.setCustomerName(order.customerName());
        orderEntity.setProductId(order.productId());
        orderEntity.setProductName(order.productName());
        orderEntity.setPrice(order.price());
        orderEntity.setQuantity(order.quantity());
         this.orderJpaRepository.saveAndFlush(orderEntity);
        return order;
    }
}
