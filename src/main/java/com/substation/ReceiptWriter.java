package com.substation;

import java.io.BufferedWriter;
import java.io.IOException;

import java.nio.file.Files;
import java.nio.file.Path;

import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {

    public static Path saveReceipt(Order order) throws IOException {

//        creates receipts directory
        Path directory = Path.of("receipts");

        Files.createDirectories(directory);

//        generate timestamp
        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        String fileName = now.format(formatter) + ".txt";

        Path filePath = directory.resolve(fileName);

//        write receipt without overwriting existing orders
        try (BufferedWriter writer = Files.newBufferedWriter(
                filePath,
                StandardOpenOption.CREATE_NEW,
                StandardOpenOption.WRITE)) {

            writer.write("SUBSTATION");
            writer.newLine();

            writer.write("Next Stop: Freshness");
            writer.newLine();
            System.out.println();


            writer.write("Order Date: " + now);
            writer.newLine();
            writer.newLine();

//            display receipt column headings
            writer.write(String.format("%-28s%10s", "DESCRIPTION", "PRICE"));
            writer.newLine();

            writer.write("--------------------------------------");
            writer.newLine();

//                display each product and its price
            for (PricedItem product : order.getProducts()) {

                String[] details = product.getDescription().split("\\R");

//                format the product price
                String price = String.format("$%.2f", product.getPrice());

//                align the product name and price
                writer.write(String.format("%-28s%10s", details[0], price));
                writer.newLine();

//                display additional sandwich details
                for (int i = 1; i < details.length; i++) {
                    writer.write("  " + details[i]);
                    writer.newLine();
                }
            }

            writer.write("--------------------------------------");
            writer.newLine();

            writer.write("Items purchased: " + order.getProducts().size());
            writer.newLine();

//            display total price
            writer.write(String.format(
                    "%-28s%10s",
                    "TOTAL",
                    String.format("$%.2f", order.getTotalPrice())
            ));

            writer.newLine();
            writer.write("Thank you for visiting SubStation!");
        }

            return filePath;
    }
}
