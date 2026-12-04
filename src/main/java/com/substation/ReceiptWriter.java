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


            writer.write("Order Date: " + now);
            writer.newLine();
            writer.newLine();

            writer.write(order.getOrderDetails());

            writer.newLine();
            writer.write("Thank you for visiting SubStation!");
        }

            return filePath;
    }
}
