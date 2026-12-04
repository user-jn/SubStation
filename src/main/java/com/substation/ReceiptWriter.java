package com.substation;

import java.io.BufferedWriter;
import java.io.IOException;

import java.nio.file.Files;
import java.nio.file.Path;

public class ReceiptWriter {

    public static Path saveReceipt(Order order) throws IOException {

//        creates receipts directory
        Path directory = Path.of("receipts");

        Files.createDirectories(directory);

        return directory;
    }
}
