package com.gestion_agricole.util;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {
    
    // Le nom de l'unité de persistance défini dans persistence.xml
    private static final String PERSISTENCE_UNIT_NAME = "GestionAgricolePU";
    
    // L'instance singleton de l'EntityManagerFactory
    private static EntityManagerFactory factory;

    // Bloc statique pour initialiser l'EntityManagerFactory une seule fois.
    static {
        try {
            // Tente de créer l'EntityManagerFactory.
            factory = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
            System.out.println("INFO: EntityManagerFactory initialisée avec succès.");
        } catch (Exception e) {
            // Erreur critique : Échec de la connexion à la base de données.
            System.err.println("FATAL: Échec de l'initialisation de l'EntityManagerFactory. Vérifiez persistence.xml.");
            e.printStackTrace();
            // Lance une RuntimeException pour que le déploiement de l'application échoue
            throw new RuntimeException("Erreur de configuration JPA (Vérifiez persistence.xml et la connexion DB).", e);
        }
    }

    
    public static EntityManagerFactory getEntityManagerFactory() {
        return factory;
    }

    public static void shutdown() {
        if (factory != null && factory.isOpen()) {
            factory.close();
            System.out.println("INFO: EntityManagerFactory fermée.");
        }
    }
}