package com.pluralsight.product;

import com.pluralsight.UI.Order;
import com.pluralsight.toppings.Topping;

import java.math.BigDecimal;
import java.util.List;

public class Pizza extends Order {
    private String crust;
    private String size;
    private boolean stuffCrust;
    private List<Topping> toppings;

    public Pizza(String crust, String size, boolean stuffCrust) {
        this.crust = crust;
        this.size = size;
        this.stuffCrust = stuffCrust;
    }

    public void addTopping(Topping topping){

    }

    public BigDecimal getPrice(){

    }
}
