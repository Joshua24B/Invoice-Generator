package com.joshuadev.invoicegen.invoicegenerator.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class LineItem implements Serializable {
    private String description;
    private BigDecimal quantity;
    private BigDecimal rate;

    public LineItem() {}

    public LineItem(String description, BigDecimal quantity, BigDecimal rate) {
        this.description = description;
        this.quantity = quantity;
        this.rate = rate;
    }

    // Calculate total for this line item
    public BigDecimal getTotal() {
        return quantity.multiply(rate).setScale(2, RoundingMode.HALF_UP);
    }

    // Getters and Setters
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getQuantity() { return quantity; }
    public void setQuantity(BigDecimal quantity) { this.quantity = quantity; }

    public BigDecimal getRate() { return rate; }
    public void setRate(BigDecimal rate) { this.rate = rate; }

    @Override
    public String toString() {
        return String.format("%s | %.2f x %.2f = %.2f",
                description, quantity, rate, getTotal());
    }
}