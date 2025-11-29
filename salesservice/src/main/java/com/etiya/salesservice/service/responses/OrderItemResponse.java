package com.etiya.salesservice.service.responses;

import java.math.BigDecimal;
import java.util.Map;

public class OrderItemResponse {
    private String productId;
    private String productOfferId;
    private String productName;
    private BigDecimal price;
    private BigDecimal discountedPrice;
    private BigDecimal discountRate;
    private Map<String, String> configurationValues;

    public OrderItemResponse() {
    }

    public OrderItemResponse(String productId, String productOfferId, String productName, BigDecimal price, BigDecimal discountedPrice, BigDecimal discountRate, Map<String, String> configurationValues) {
        this.productId = productId;
        this.productOfferId = productOfferId;
        this.productName = productName;
        this.price = price;
        this.discountedPrice = discountedPrice;
        this.discountRate = discountRate;
        this.configurationValues = configurationValues;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductOfferId() {
        return productOfferId;
    }

    public void setProductOfferId(String productOfferId) {
        this.productOfferId = productOfferId;
    }

    public BigDecimal getDiscountRate() {
        return discountRate;
    }

    public void setDiscountRate(BigDecimal discountRate) {
        this.discountRate = discountRate;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getDiscountedPrice() {
        return discountedPrice;
    }

    public void setDiscountedPrice(BigDecimal discountedPrice) {
        this.discountedPrice = discountedPrice;
    }

    public Map<String, String> getConfigurationValues() {
        return configurationValues;
    }

    public void setConfigurationValues(Map<String, String> configurationValues) {
        this.configurationValues = configurationValues;
    }
}
