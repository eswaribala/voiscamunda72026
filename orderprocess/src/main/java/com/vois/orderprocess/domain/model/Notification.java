package com.vois.orderprocess.domain.model;

public record Notification(long orderId, String message,String processInstanceId) {

}
