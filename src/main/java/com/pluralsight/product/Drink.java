package com.pluralsight.product;

import com.pluralsight.UI.Order;

import java.math.BigDecimal;

public class Drink implements Product {
    private String size;
    private String flavor;

    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    public BigDecimal getPrice(){
        BigDecimal price = BigDecimal.ZERO;

        switch (size){
            case "small" -> price = new BigDecimal("2.00");
            case "medium" -> price = new BigDecimal("2.50");
            case "large" -> price = new BigDecimal("3.00");
        }

        return price;
    }

    @Override
    public String getDescription() {
        return "Drinks: " + getPrice();
    }
}
