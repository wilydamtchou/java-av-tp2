package com.m2i.app;

import java.util.List;

import com.m2i.model.Client;
import com.m2i.model.Compte;
import com.m2i.model.DataGenerator;
import com.m2i.model.TotalSoldeTask;
import com.m2i.utils.DynamicObject;
import com.m2i.utils.InspecterClasse;

public class Main {

	public static void main(String[] args) {
		List<Client> clients = DataGenerator.generateClients();
		List<Compte> comptes = DataGenerator.generateComptes(clients);
		// Tâche 1 : Calcul global avec Fork/Join
		System.out.println("\nTâche 1 : Calcul global avec Fork/Join");
		double soldeGlobal = TotalSoldeTask.executer(comptes);
		System.out.println("💰 Solde global de la banque : " + soldeGlobal + " €");

		// Tâche 2 : Analyse d’une classe
		System.out.println("\nTâche 2 : Analyse d’une classe");
		InspecterClasse.inspecterClasse("com.m2i.model.Client");

		// Tâche 3 : Instances et méthodes dynamiques
		System.out.println("\nTâche 3 : Instances et méthodes dynamiques");
		DynamicObject.objectAppelDynamique("com.m2i.model.Client");
	}

}
