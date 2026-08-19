package com.joshuadev.invoicegen.invoicegenerator.model;

import  java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Invoice implements  Serializable{
    private String invoiceNumber;
    private LocalDate date;
    private LocalDate dueDate;
    private Client client;
    private List<LineItem> items;
    private BigDecimal taxRate;
    private String currency;
    private String status; // DRAFT, SENT, PAID, OVERDUE

    public Invoice() {
        this.items = new ArrayList<>();
        this.date = LocalDate.now();
        this.status = "DRAFT";
        this.currency = "USD";
        this.taxRate = BigDecimal.ZERO;
    }

    // Calculated fields
    public BigDecimal getSubtotal() {
        return items.stream()
                .map(LineItem::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal getTaxAmount() {
        return getSubtotal().multiply(taxRate)
                .divide(new BigDecimal("100"))
                .setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal getTotal() {
        return getSubtotal().add(getTaxAmount())
                .setScale(2, RoundingMode.HALF_UP);
    }

    // Add/Remove items
    public void addItem(LineItem item) {
        items.add(item);
    }

    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
        }
    }

    public void clearItems() {
        items.clear();
    }

    // Getters and Setters
    public String getInvoiceNumber() { return invoiceNumber; }
    public void setInvoiceNumber(String invoiceNumber) { this.invoiceNumber = invoiceNumber; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public List<LineItem> getItems() { return items; }
    public void setItems(List<LineItem> items) { this.items = items; }

    public BigDecimal getTaxRate() { return taxRate; }
    public void setTaxRate(BigDecimal taxRate) { this.taxRate = taxRate; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

