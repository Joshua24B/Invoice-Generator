package com.joshuadev.invoicegen.invoicegenerator.service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSerializer;
import com.joshuadev.invoicegen.invoicegenerator.model.Invoice;

import java.io.*;
import java.time.LocalDate;

public class StorageService {

    private final Gson gson;

    public StorageService() {
        this.gson = new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(LocalDate.class,
                        (JsonSerializer<LocalDate>) (date, type, context) ->
                                context.serialize(date.toString()))
                .registerTypeAdapter(LocalDate.class,
                        (JsonDeserializer<LocalDate>) (json, type, context) ->
                                LocalDate.parse(json.getAsString()))
                .create();
    }

    public void saveDraft(Invoice invoice, String filePath) throws IOException {
        try (Writer writer = new FileWriter(filePath)) {
            gson.toJson(invoice, writer);
        }
    }

    public Invoice loadDraft(String filePath) throws IOException {
        try (Reader reader = new FileReader(filePath)) {
            return gson.fromJson(reader, Invoice.class);
        }
    }
}