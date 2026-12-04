package com.pluralsight.product;

import com.pluralsight.UI.Order;
import com.pluralsight.toppings.Topping;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pizza implements Product {
    private String crust;
    private String size;
    private boolean stuffedCrust;
    private List<Topping> toppings;

    public Pizza(String crust, String size, boolean stuffedCrust) {
        this.crust = crust;
        this.size = size;
        this.stuffedCrust = stuffedCrust;
        this.toppings = new ArrayList<>();
    }

    public String getCrust() {
        return crust;
    }

    public void setCrust(String crust) {
        this.crust = crust;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }

    public void addTopping(Topping topping){
        toppings.add(topping);
    }

    public BigDecimal getPrice(){
        BigDecimal price = BigDecimal.ZERO;

        if (size.equalsIgnoreCase("8")){
            price = new BigDecimal("8.50");
        } else if (size.equalsIgnoreCase("12")) {
            price = new BigDecimal("12.00");
        } else if (size.equalsIgnoreCase("16")) {
            price = new BigDecimal("16.50");
        }

        for (Topping topping : toppings) {
            price = price.add(topping.getPrice(size));
        }

        return price;
    }

    @Override
    public String getDescription() {
        return "Pizza: " + getPrice();
    }
}
