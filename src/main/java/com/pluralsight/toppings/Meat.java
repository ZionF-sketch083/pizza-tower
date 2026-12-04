package com.pluralsight.toppings;

import java.math.BigDecimal;

public class Meat extends Premium{


    public Meat(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public BigDecimal getPrice(String size){
        BigDecimal price = BigDecimal.ZERO;

        switch (size){
            case "8" -> {price = BigDecimal.valueOf(1.00);
                if (isExtra()){
                    price = BigDecimal.valueOf(1.00).add(BigDecimal.valueOf(0.50));
                }
                break;
            }
            case "12" -> {price = BigDecimal.valueOf(2.00);
                if (isExtra()){
                    price = BigDecimal.valueOf(2.00).add(BigDecimal.valueOf(1.00));
                }
                break;
            }
            case "16" -> {price = BigDecimal.valueOf(3.00);
                if (isExtra()){
                    price = BigDecimal.valueOf(3.00).add(BigDecimal.valueOf(1.50));
                }
                break;
            }
        }

        return price;
    }
}
