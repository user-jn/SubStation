package com.substation;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private final List<PricedItem> products = new ArrayList<>();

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

//    calculate the total price using streams
    public double getTotalPrice() {

        double totalPrice = products.stream()
                .mapToDouble(PricedItem::getPrice)
                .sum();

        return totalPrice;
    }

//    generate complete order details
    public String getOrderDetails() {

        StringBuilder details = new StringBuilder();

        for (PricedItem product : products) {

            details.append(product.getDescription())
                    .append("\n");

            details.append(String.format(
                    "Price: $%.2f%n%n", product.getPrice()));
        }
        details.append(String.format(
                "Total: $%.2f%n", getTotalPrice()));

        return details.toString();

        }
}
