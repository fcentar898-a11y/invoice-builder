package com.appbuilder.invoicegenerator;

import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
public class InvoiceRequest {
    private String documentType;
    private String documentNumber;
    private String issueDate;
    private String dueDate;
    private String currency;
    private String accentColor;
    private String logoBase64;

    private String senderName;
    private String senderEmail;
    private String senderAddress;
    private String senderTaxId;
    private String paymentDetails;

    private String clientName;
    private String clientEmail;
    private String clientAddress;

    private List<InvoiceItem> items = new ArrayList<>();
    private double taxRate;
    private String notes;

    public double getSubtotal() {
        if (items == null) return 0;
        return items.stream().mapToDouble(InvoiceItem::getTotal).sum();
    }

    public double getTaxAmount() {
        return getSubtotal() * (taxRate / 100.0);
    }

    public double getGrandTotal() {
        return getSubtotal() + getTaxAmount();
    }
}
