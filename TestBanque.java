package com.banque.app;

/**
 * Classe principale pour tester les fonctionnalités de la banque
 */
public class TestBanque {
    public static void main(String[] args) {
        // 1. Création d'une instance de la banque nommée 'MarocBank'
        // Capacité maximale : 1500 comptes
        Banque marocBank = new Banque("MarocBank", 1500);

        // 2. Création de trois nouveaux comptes bancaires
        // Paramètres : Titulaire, Solde initial, Découvert autorisé
        CompteBancaire c1 = new CompteBancaire("Maymuna", 1000.0, 500.0);
        CompteBancaire c2 = new CompteBancaire("Ahmed", 2000.0, 200.0);
        CompteBancaire c3 = new CompteBancaire("Sara", 500.0, 100.0);

        // 3. Ajout des comptes créés au système de la banque
        marocBank.ajouterCompte(c1);
        marocBank.ajouterCompte(c2);
        marocBank.ajouterCompte(c3);

        // 4. Test des opérations bancaires sur le compte c1
        System.out.println("--- Tests sur le compte de c1 ---");
        c1.deposer(500.0);  // Test de dépôt
        c1.retirer(200.0); // Test de retrait

        // 5. Test de l'opération de virement entre c2 et c3
        System.out.println("\n--- Test de virement ---");
        c2.virementVers(c3, 300.0); // Transférer 300 MAD de c2 vers c3

        // 6. Affichage des informations de tous les comptes de la banque
        marocBank.afficherTous();

        // 7. Affichage des statistiques globales (Variables statiques)
        System.out.println("\n--- Statistiques Globales ---");
        System.out.println("Nombre total de comptes dans le système : " + CompteBancaire.getNbComptes());
        System.out.println("Taux d'intérêt annuel appliqué : " + CompteBancaire.getTauxInteretAnnuel());
    }
}
