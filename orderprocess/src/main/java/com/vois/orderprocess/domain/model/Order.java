package com.vois.orderprocess.domain.model;

import lombok.Data;


public record Order(long orderId, String customerId, String customerName, String productId, String productName, double price, int quantity) {

         public Order{

             if( customerId == null || customerId.isEmpty()) {
                 throw new IllegalArgumentException("Customer ID cannot be null or empty");
             }
             if( customerName == null || customerName.isEmpty()) {
                 throw new IllegalArgumentException("Customer Name cannot be null or empty");
             }
                if( productId == null || productId.isEmpty()) {
                    throw new IllegalArgumentException("Product ID cannot be null or empty");
                }
                if( productName == null || productName.isEmpty()) {
                    throw new IllegalArgumentException("Product Name cannot be null or empty");
                }
                if(quantity <= 0) {
                    throw new IllegalArgumentException("Quantity must be greater than zero");
                }
         }

}
