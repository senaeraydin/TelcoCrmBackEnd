package com.etiya.searchservice.domain;

public class Order {
    private String orderId;
    private String billingAccountId;

    public Order(String orderId, String billingAccountId) {
        this.orderId = orderId;
        this.billingAccountId = billingAccountId;
    }

    public Order() {
    }

    public String getBillingAccountId() {
        return billingAccountId;
    }

    public void setBillingAccountId(String billingAccountId) {
        this.billingAccountId = billingAccountId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
}
