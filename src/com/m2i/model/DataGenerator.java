package com.m2i.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

public class DataGenerator {
	
	public static List<Client> generateClients() {
        List<Client> clients = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            clients.add(new Client(UUID.randomUUID().toString(), "Client_" + (i + 1)));
        }
        return clients;
    }

    public static List<Compte> generateComptes(List<Client> clients) {
        List<Compte> comptes = new ArrayList<>();
        for (Client client : clients) {
            for (int i = 0; i < 2; i++) {
                Compte compte = new Compte(
                    UUID.randomUUID().toString(),
                    client.getId(),
                    ThreadLocalRandom.current().nextBoolean() ? TypeCompte.COURANT : TypeCompte.EPARGNE,
                    ThreadLocalRandom.current().nextDouble(-1000, 5000)
                );
                client.getComptes().add(compte);
                comptes.add(compte);
            }
        }
        return comptes;
    }

    public static List<Transaction> generateTransactions(List<Compte> comptes) {
        List<Transaction> transactions = new ArrayList<>();
        for (Compte compte : comptes) {
            for (int i = 0; i < 5; i++) {
                Transaction tx = new Transaction(
                    UUID.randomUUID().toString(),
                    compte.getId(),
                    ThreadLocalRandom.current().nextBoolean() ? TypeTransaction.DEBIT : TypeTransaction.CREDIT,
                    ThreadLocalRandom.current().nextDouble(-500, 1000),
                    new Date()
                );
                compte.getTransactions().add(tx);
                transactions.add(tx);
            }
        }
        return transactions;
    }
}
