package com.m2i.model;

import java.util.ArrayList;
import java.util.List;

enum TypeCompte  {COURANT, EPARGNE}

public class Compte {
	private String id;
    private String clientId;
    private TypeCompte type;
    private double balance;
    private List<Transaction> transactions;

    public Compte(String id, String clientId, TypeCompte type, double balance) {
        this.id = id;
        this.clientId = clientId;
        this.type = type;
        this.balance = balance;
        transactions = new ArrayList<Transaction>();
    }

    // Getters & Setters
    public String getId() { return id; }
    public String getClientId() { return clientId; }
    public TypeCompte getType() { return type; }
    public double getBalance() { return balance; }
    public List<Transaction> getTransactions() { return transactions; }
    public void setTransactions(List<Transaction> transactions) { this.transactions = transactions; }

    @Override
    public String toString() {
        return "Compte{id='" + id + "', type='" + type + "', balance=" + balance + "}";
    }
}
