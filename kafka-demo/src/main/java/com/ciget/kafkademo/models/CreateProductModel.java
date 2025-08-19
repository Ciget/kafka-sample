package com.ciget.kafkademo.models;

import java.math.BigDecimal;

public class CreateProductModel {
    private String Title;
    private BigDecimal Price;
    private Integer Quantity;

    public String getTitle() {
        return Title;
    }
    public void setTitle(String title) {
        Title = title;
    }
    public BigDecimal getPrice() {
        return Price;
    }
    public void setPrice(BigDecimal price) {
        Price = price;
    }
    public Integer getQuantity() {
        return Quantity;
    }
    public void setQuantity(Integer quantity) {
        Quantity = quantity;
    }

}
