package com.joshuadev.invoicegen.invoicegenerator.service;

import com.itextpdf.text.pdf.PdfPCell;
import com.joshuadev.invoicegen.invoicegenerator.model.Invoice;
import com.joshuadev.invoicegen.invoicegenerator.model.LineItem;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileOutputStream;
import java.time.format.DateTimeFormatter;

public class PDFGenerator {

    public void generatePDF(Invoice invoice, String filePath) throws Exception {
        Document document = new Document();
        PdfWriter.getInstance(document, new FileOutputStream(filePath));
        document.open();

        // Title
        Font titleFont = new Font(Font.FontFamily.HELVETICA, 24, Font.BOLD, BaseColor.DARK_GRAY);
        Paragraph title = new Paragraph("INVOICE", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);
        document.add(new Paragraph(" "));

        // Invoice Details
        document.add(new Paragraph("Invoice #: " + invoice.getInvoiceNumber()));
        document.add(new Paragraph("Date: " + invoice.getDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))));
        document.add(new Paragraph("Due Date: " + invoice.getDueDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))));
        document.add(new Paragraph("Status: " + invoice.getStatus()));
        document.add(new Paragraph(" "));

        // Client Details
        Font boldFont = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
        document.add(new Paragraph("Bill To:", boldFont));
        if (invoice.getClient() != null) {
            document.add(new Paragraph(invoice.getClient().getName()));
            if (invoice.getClient().getAddress() != null && !invoice.getClient().getAddress().isEmpty()) {
                document.add(new Paragraph(invoice.getClient().getAddress()));
            }
            if (invoice.getClient().getEmail() != null && !invoice.getClient().getEmail().isEmpty()) {
                document.add(new Paragraph(invoice.getClient().getEmail()));
            }
        }
        document.add(new Paragraph(" "));

        // Items Table
        PdfPTable table = new PdfPTable(4);
        table.setWidths(new float[]{4f, 1.5f, 1.5f, 2f});

        // Header
        addTableCell(table, "Description", true);
        addTableCell(table, "Quantity", true);
        addTableCell(table, "Rate", true);
        addTableCell(table, "Total", true);

        // Data rows
        for (LineItem item : invoice.getItems()) {
            addTableCell(table, item.getDescription(), false);
            addTableCell(table, String.format("%.2f", item.getQuantity()), false);
            addTableCell(table, String.format("%.2f", item.getRate()), false);
            addTableCell(table, String.format("%.2f", item.getTotal()), false);
        }

        // Empty row for spacing
        for (int i = 0; i < 4; i++) {
            addTableCell(table, "", false);
        }

        // Totals
        addTableCell(table, "", false);
        addTableCell(table, "", false);
        addTableCell(table, "Subtotal:", true);
        addTableCell(table, String.format("%.2f", invoice.getSubtotal()), false);

        addTableCell(table, "", false);
        addTableCell(table, "", false);
        addTableCell(table, "Tax (" + invoice.getTaxRate() + "%):", true);
        addTableCell(table, String.format("%.2f", invoice.getTaxAmount()), false);

        addTableCell(table, "", false);
        addTableCell(table, "", false);
        addTableCell(table, "TOTAL:", true);
        addTableCell(table, String.format("%.2f", invoice.getTotal()), false);

        document.add(table);
        document.close();
    }

    private void addTableCell(PdfPTable table, String text, boolean bold) {
        Font font = bold ? new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD)
                : new Font(Font.FontFamily.HELVETICA, 10);
        Phrase phrase = new Phrase(text, font);
        PdfPCell cell = new PdfPCell(phrase);
        cell.setPadding(5);
        if (bold) {
            cell.setBackgroundColor(new BaseColor(200, 200, 200));
        }
        table.addCell(cell);
    }
}
