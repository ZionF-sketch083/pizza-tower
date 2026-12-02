package com.pluralsight.product;

import java.math.BigDecimal;

public abstract class Product {
    private BigDecimal price;

    public abstract BigDecimal getPrice();
}
