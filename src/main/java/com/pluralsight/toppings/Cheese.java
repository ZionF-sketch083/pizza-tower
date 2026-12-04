package com.pluralsight.toppings;

import java.math.BigDecimal;

public class Cheese extends Premium{

    public Cheese(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public BigDecimal getPrice(String size){
        BigDecimal price = BigDecimal.ZERO;

        switch (size){
            case "8" -> {price = BigDecimal.valueOf(0.75);
                if (isExtra()){
                    price = BigDecimal.valueOf(0.75).add(BigDecimal.valueOf(0.30));
                }
            }
            case "12" -> {price = BigDecimal.valueOf(1.50);
                if (isExtra()){
                    price = BigDecimal.valueOf(1.50).add(BigDecimal.valueOf(0.60));
                }
            }
            case "16" -> {price = BigDecimal.valueOf(2.25);
                if (isExtra()){
                    price = BigDecimal.valueOf(2.25).add(BigDecimal.valueOf(0.90));
                }

            }
        }

        return price;
    }
}
