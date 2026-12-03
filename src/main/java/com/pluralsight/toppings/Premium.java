package com.pluralsight.toppings;

import java.math.BigDecimal;

public class Premium extends Topping{
    private boolean extra;

    public Premium(String name, boolean extra) {
        super(name);
        this.extra = extra;
    }

    public boolean isExtra() {
        return extra;
    }

    public void setExtra(boolean extra) {
        this.extra = extra;
    }

    @Override
    public BigDecimal getPrice(String size) {
        return null;
    }
}
