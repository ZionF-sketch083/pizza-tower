package com.pluralsight.toppings;

import java.math.BigDecimal;

public class Meat extends Premium{


    public Meat(String name, boolean extra) {
        super(name, extra);
    }

    public BigDecimal getPrice(String size){
        BigDecimal price = BigDecimal.ZERO;

        switch (size){
            case "8" -> {price = BigDecimal.valueOf(1.00);
                if (isExtra()){
                    price = BigDecimal.valueOf(1.00).add(BigDecimal.valueOf(0.50));
                }
            }
            case "12" -> {price = BigDecimal.valueOf(2.00);
                if (isExtra()){
                    price = BigDecimal.valueOf(2.00).add(BigDecimal.valueOf(1.00));
                }
            }
            case "16" -> {price = BigDecimal.valueOf(3.00);
                if (isExtra()){
                    price = BigDecimal.valueOf(3.00).add(BigDecimal.valueOf(1.50));
                }

            }
        }

        return price;
    }
}
