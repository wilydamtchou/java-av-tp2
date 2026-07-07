package com.m2i.utils;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

public class InspecterClasse {
	public static void inspecterClasse(String nomCompletClasse) {
        try {
            // Chargement dynamique de la classe
            Class<?> cl = Class.forName(nomCompletClasse);
            System.out.println("Analyse de la classe : " + cl.getName());
            System.out.println("-------------------Attributs------------------");
            // Récupération de toutes les méthodes déclarées
            Field[] fields = cl.getDeclaredFields();
            for (Field f : fields) {
                // Décodage des modificateurs (public, private, static, etc.)
                String modificateurs = Modifier.toString(f.getModifiers());
                // Type
                String type = f.getType().getSimpleName();
                // Nom de l'attribut
                String nomAttribut = f.getName();
                System.out.printf("%s %s %s()%n", modificateurs, type, nomAttribut);
            }
            System.out.println("-------------------Constructeurs------------------");
            // Récupération de tous les Constructeurs déclarés
            Constructor[] constructeurs = cl.getDeclaredConstructors();
            for (Constructor c : constructeurs) {
                // Décodage des modificateurs (public, private, static, etc.)
                String modificateurs = Modifier.toString(c.getModifiers());
                // Paramètres
                String parametres = Arrays.toString(c.getParameterTypes());
                // Nom de la méthode
                String nomMethode = c.getName();
                System.out.printf("%s %s(%s)%n", modificateurs, nomMethode, parametres);
            }
            System.out.println("-------------------Méthodes------------------");
            // Récupération de toutes les méthodes déclarées
            Method[] methodes = cl.getDeclaredMethods();
            for (Method m : methodes) {
                // Décodage des modificateurs (public, private, static, etc.)
                String modificateurs = Modifier.toString(m.getModifiers());
                // Type de retour
                String typeRetour = m.getReturnType().getSimpleName();
                // Nom de la méthode
                String nomMethode = m.getName();
                System.out.printf("%s %s %s()%n", modificateurs, typeRetour, nomMethode);
            }
        } catch (ClassNotFoundException e) {
            System.err.println("Classe introuvable : " + nomCompletClasse);
        }
    }

}
