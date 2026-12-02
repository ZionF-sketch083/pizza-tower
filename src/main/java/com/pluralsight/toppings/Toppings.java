package com.pluralsight.toppings;

import com.pluralsight.product.Pizza;

import java.math.BigDecimal;

public abstract class Toppings extends Pizza {
    private String name;

    public Toppings(String name) {
        this.name = name;
    }

    public abstract BigDecimal getPrice(String size);
}
