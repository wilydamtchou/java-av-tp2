package com.m2i.model;

import java.text.SimpleDateFormat;
import java.util.Date;

enum TypeTransaction {DEBIT, CREDIT}

public class Transaction {
	private String id;
    private String accountId;
    private TypeTransaction type;
    private double amount;
    private Date date;

    public Transaction(String id, String accountId, TypeTransaction type, double amount, Date date) {
        this.id = id;
        this.accountId = accountId;
        this.type = type;
        this.amount = amount;
        this.date = date;
    }

    // Getters
    public String getId() { return id; }
    public String getAccountId() { return accountId; }
    public TypeTransaction getType() { return type; }
    public double getAmount() { return amount; }
    public Date getDate() { return date; }

    @Override
    public String toString() {
    	// Définir le format souhaité
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        // Formater la date en chaîne
        String formattedDate = formatter.format(date);
        
        return "Transaction{id='" + id + "', type='" + type + "', amount=" + amount + ", date='" + formattedDate + "'}";
    }
}
