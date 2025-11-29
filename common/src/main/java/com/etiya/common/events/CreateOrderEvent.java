package com.etiya.common.events;

public record CreateOrderEvent(String orderId, String billingAccountId) {
}
