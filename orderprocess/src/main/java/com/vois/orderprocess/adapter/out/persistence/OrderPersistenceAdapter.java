package com.vois.orderprocess.adapter.out.persistence;

import com.vois.orderprocess.application.port.out.OrderRepositoryPort;
import com.vois.orderprocess.domain.model.Order;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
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

    @Override
    public void cancelOrder(long orderId) {
        this.orderJpaRepository.findById(orderId).ifPresentOrElse(orderEntity -> {
            orderEntity.setStatus("Cancelled");
            this.orderJpaRepository.saveAndFlush(orderEntity);
            log.info("Order with Order Id {} has been cancelled", orderId);
        }, () -> {
            log.warn("Order with Order Id {} not found", orderId);
            throw new RuntimeException("Order with Order Id " + orderId + " not found");
        });
    }
}
