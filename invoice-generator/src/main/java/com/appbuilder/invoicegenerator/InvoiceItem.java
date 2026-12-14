package com.appbuilder.invoicegenerator;

import lombok.Data;

@Data
public class InvoiceItem {
    private String description;
    private int quantity;
    private double unitPrice;

    public double getTotal() {
        return quantity * unitPrice;
    }
}
