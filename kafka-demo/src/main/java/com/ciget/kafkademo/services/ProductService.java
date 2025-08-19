package com.ciget.kafkademo.services;

import com.ciget.kafkademo.models.CreateProductModel;

import java.math.BigDecimal;

public interface ProductService {
    String createProduct(CreateProductModel product);
}
