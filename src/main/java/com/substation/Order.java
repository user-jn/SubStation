package com.substation;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private final List<PricedItem> products = new ArrayList();

//    add a product to the order
    public void addItem(PricedItem product) {
        products.add(product);
    }

//        return all products
    public List<PricedItem> getProducts() {
        return List.copyOf(products);
    }

//    check whether the order contains any products
    public boolean isEmpty() {
        return products.isEmpty();
    }

//    calculate the total price
    public double getTotalPrice() {

        double totalPrice = 0;

        for (PricedItem product : products) {
            totalPrice += product.getPrice();
        }
        return totalPrice;
    }

}
