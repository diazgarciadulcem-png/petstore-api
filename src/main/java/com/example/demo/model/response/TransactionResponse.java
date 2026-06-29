package com.example.demo.model.response;

import java.time.LocalDateTime;
import java.util.UUID;

public class TransactionResponse {

    private String transactionId;
    private LocalDateTime dateCreated;
    private String status;
    private String name;

    public TransactionResponse(String status, String name) {
        this.transactionId = UUID.randomUUID().toString();
        this.dateCreated = LocalDateTime.now();
        this.status = status;
        this.name = name;
    }

    public String getTransactionId() { return transactionId; }
    public LocalDateTime getDateCreated() { return dateCreated; }
    public String getStatus() { return status; }
    public String getName() { return name; }
}