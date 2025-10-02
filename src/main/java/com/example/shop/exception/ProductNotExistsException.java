package com.example.shop.exception;

public class ProductNotExistsException extends IllegalArgumentException {
    public ProductNotExistsException(String product_not_found) {
        super(product_not_found);
    }
}
