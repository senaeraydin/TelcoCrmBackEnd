package com.etiya.salesservice.service.responses;

import org.joda.time.DateTime;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class OrderResponse {

    private String orderId;
    private BigDecimal totalAmount;
    private String serviceAddress;
    private LocalDate orderDate;
    private List<OrderItemResponse> orderItems;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getServiceAddress() {
        return serviceAddress;
    }

    public void setServiceAddress(String serviceAddress) {
        this.serviceAddress = serviceAddress;
    }

    public List<OrderItemResponse> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItemResponse> orderItems) {
        this.orderItems = orderItems;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public OrderResponse() {
    }

    public OrderResponse(String orderId, BigDecimal totalAmount, String serviceAddress, LocalDate orderDate, List<OrderItemResponse> orderItems) {
        this.orderId = orderId;
        this.totalAmount = totalAmount;
        this.serviceAddress = serviceAddress;
        this.orderDate = orderDate;
        this.orderItems = orderItems;
    }
}