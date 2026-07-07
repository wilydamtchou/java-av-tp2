TP Atelier 2 – La programmation réflexive

Objectifs pédagogiques

À l’issue de cet atelier, les participants seront capables de :
•	Implémenter un traitement massif avec Fork/Join (RecursiveTask) 
•	Comprendre et utiliser les outils de la programmation réflexive pour analyser les classes, créer des instances d’objets et appeler des méthodes dynamiquement

Prérequis

•	Eclipse installé
•	Projet M2iBank structuré avec les packages : com.m2i.model, com.m2i.utils, com.m2i.app etc.

Contexte pédagogique

L’application M2iBank évolue pour effectuer des traitements massifs et utiliser la rétrospection afin d’améliorer le monitoring de l’application. Vous êtes chargé de développer ces fonctionnalités tout en assurant la fiabilité et la robustesse du système.





Tâches à réaliser

Tâche 1 : Fork/Join : Calcul parallèle des soldes par client (CalculParalleleSoldes.java)
• Définir les structures (Client, Compte, Transaction, TypeCompte, TypeTransaction) 
• Utilisez un ExecutorService avec un pool fixe. 
• Pour chaque client, soumettez une tâche Callable qui : 
• Filtre ses comptes 
• Calcule la somme des soldes 
• Retourne un Map.Entry<String, Double> (clientId → solde total) 
• Affichez les résultats avec Future.get().

Tâche 2 : Analyse d’une classe
•	Créer une classe d’inspection génrique InspecterClasse dans le module utils qui permet d’afficher le nom de la classe inspectée donnée ainsi que ses attributs et ses méthodes

Tâche 3 : créer des instances d’objets et appeler des méthodes dynamiquement

•	Créer une classe DynamicObject dans le module utils qui permet d’instancier dynamiquement une classe donnée
