package com.joshuadev.invoicegen.invoicegenerator.utils;

import java.io.*;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

public class InvoiceNumberGenerator {
    private static final String COUNTER_FILE = "invoice_counter.txt";
    private int counter;

    public InvoiceNumberGenerator() {
        this.counter = loadCounter();
    }

    public String generateNext() {
        this.counter++;
        saveCounter(this.counter);

        String monthYear = YearMonth.now().format(DateTimeFormatter.ofPattern("yyyyMM"));
        return String.format("INV-%s-%04d", monthYear, this.counter);
    }

    private int loadCounter() {
        File file = new File(COUNTER_FILE);
        if (!file.exists()) {
            return 0;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            return Integer.parseInt(reader.readLine().trim());
        } catch (IOException | NumberFormatException e) {
            return 0;
        }
    }

    private void saveCounter(int counter) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(COUNTER_FILE))) {
            writer.write(String.valueOf(counter));
        } catch (IOException e) {
            System.err.println("Failed to save counter: " + e.getMessage());
        }
    }
}
