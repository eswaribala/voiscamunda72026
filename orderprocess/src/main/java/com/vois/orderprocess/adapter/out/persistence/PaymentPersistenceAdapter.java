package com.vois.orderprocess.adapter.out.persistence;

import com.github.javafaker.Faker;
import com.vois.orderprocess.application.port.out.PaymentGatewayPort;
import com.vois.orderprocess.domain.model.Payment;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
@Slf4j
public class PaymentPersistenceAdapter implements PaymentGatewayPort {
   private Faker faker;
   private final PaymentJpaRepository paymentJpaRepository;
   public PaymentPersistenceAdapter(PaymentJpaRepository paymentJpaRepository) {
        this.paymentJpaRepository = paymentJpaRepository;
        this.faker= new Faker();
    }
    @Override
    public Payment deductPayment(long orderId, double amount) {
       long paymentId = Long.parseLong(faker.number().digits(10));// Generate a unique payment ID (you can use a sequence or UUID)
     PaymentEntity existingPaymentEntity=paymentJpaRepository.findById(paymentId)
             .orElse(null);
     PaymentEntity newPaymentEntity=null;
        if(existingPaymentEntity==null) {

            PaymentEntity paymentEntity = new PaymentEntity(paymentId, orderId, amount, true,false);
            newPaymentEntity=paymentJpaRepository.save(paymentEntity);
        }
        if(newPaymentEntity==null){

            return new Payment(paymentId, orderId, amount, false);
        }else if(newPaymentEntity.getAmount()>50000){

            log.info("Payment with Payment Id {} has been deducted for Order Id {} but amount exceeds limit", paymentId, orderId);
            return new Payment(paymentId, orderId, amount, false);
        }

        else {

            log.info("Payment with Payment Id {} has been deducted for Order Id {}", paymentId, orderId);
            return new Payment(paymentId, orderId, amount, true);
        }
    }

    @Override
    public Payment refundPayment(long paymentId) {
        PaymentEntity existingPaymentEntity=paymentJpaRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        existingPaymentEntity.setRefundStatus(true);
        paymentJpaRepository.save(existingPaymentEntity);
        log.info("Payment with Payment Id {} has been refunded for Order Id {}", paymentId, existingPaymentEntity.getOrderId());
        return new Payment(existingPaymentEntity.getPaymentId(), existingPaymentEntity.getOrderId(), existingPaymentEntity.getAmount(), existingPaymentEntity.isRefundStatus());
    }
}
