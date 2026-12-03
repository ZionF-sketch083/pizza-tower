package com.pluralsight.UI;

import com.pluralsight.product.Product;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<Product> products;

    public Order(List<Product> products) {
        this.products = new ArrayList<>();
    }

    public void addProduct(Product product){
        products.add(product);
    }

    public BigDecimal getTotal(){
        BigDecimal total = BigDecimal.ZERO;

        for (Product product : products) {
            total = total.add(product.getPrice());
        }

        return total;
    }

    public boolean isEmpty(){
        return products.isEmpty();
    }


}
