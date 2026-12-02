package com.pluralsight.toppings;

import com.pluralsight.product.Pizza;

import java.math.BigDecimal;

public abstract class Topping extends Pizza {
    private String name;

    public Topping(String crust, String size, boolean stuffCrust, String name) {
        super(crust, size, stuffCrust);
        this.name = name;
    }

    public abstract BigDecimal getPrice(String size);
}
