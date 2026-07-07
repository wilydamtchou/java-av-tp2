package com.m2i.utils;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class DynamicObject {
	public static void objectAppelDynamique(String nomCompletClasse) {
		try {
			Class<?> cl = Class.forName(nomCompletClasse);
			// Récupère le constructeur Utilisateur(String, String)
			Constructor<?> constructeur = cl.getDeclaredConstructor(String.class, String.class);

			// Instanciation en passant les valeurs réelles
			Object instance = constructeur.newInstance("1", "Alice");

			// 1. Récupération de la méthode via son nom et la liste de ses types de paramètres
			Method methode = cl.getDeclaredMethod("toString");

			// 2. Invocation sur l'instance avec les arguments réels
			// Le résultat est renvoyé sous forme d'Object, à caster si nécessaire
			Object resultat = methode.invoke(instance);
			
			System.out.println(resultat);

		} catch (ClassNotFoundException e) {
			System.err.println("Classe introuvable : " + nomCompletClasse);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
