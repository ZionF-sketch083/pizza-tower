package com.pluralsight.product;

import com.pluralsight.UI.Order;

import java.math.BigDecimal;

public class Drinks extends Order {
    private String size;
    private String flavor;

    public Drinks(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    public BigDecimal getPrice(){
        return getPrice();
    }
}
