package com.pluralsight.UI;

import com.pluralsight.product.Product;

import java.math.BigDecimal;
import java.util.List;

public class Order {
    private List<Product> products;

    public void addProduct(){
        for (Product product : products) {
            System.out.println(product);
        }


    }

    public BigDecimal getTotal(){
        BigDecimal total = BigDecimal.ZERO;

        for (Product product : products) {
            total = total.add(product.getPrice());
        }

        return total;
    }


}
