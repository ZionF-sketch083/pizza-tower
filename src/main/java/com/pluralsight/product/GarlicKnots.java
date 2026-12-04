package com.pluralsight.product;

import com.pluralsight.UI.Order;

import java.math.BigDecimal;

public class GarlicKnots implements Product {

    public BigDecimal getPrice(){
        return new BigDecimal("1.50");
    }

    @Override
    public String getDescription() {
        return "Garlic Knots:  " + getPrice();
    }


}
