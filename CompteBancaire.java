package com.banque.app;

	public class CompteBancaire {
	    private int numero;
	    private String titulaire;
	    private double solde;
	    private double decouvertAutorise;

	    private static int nbComptes = 0;
	    private static double tauxInteretAnnuel = 0.03;

	    // Constructeur par défaut
	    public CompteBancaire() {
	        nbComptes++;
	        this.numero = nbComptes;
	        this.titulaire = "Inconnu";
	        this.solde = 0.0;
	        this.decouvertAutorise = 0.0;
	    }

	    // Constructeur paramétré
	    public CompteBancaire(String titulaire, double soldeInitial, double decouvert) {
	        nbComptes++;
	        this.numero = nbComptes;
	        this.titulaire = titulaire;
	        this.solde = soldeInitial;
	        this.decouvertAutorise = decouvert;
	    }

	    public void afficher() {
	        System.out.println("Compte N°: " + numero + " | Titulaire: " + titulaire + 
	                           " | Solde: " + solde + " MAD | Découvert: " + decouvertAutorise);
	    }

	    public void deposer(double montant) {
	        if (montant > 0) {
	            this.solde += montant;
	            System.out.println("Dépôt de " + montant + " MAD effectué.");
	        }
	    }

	    public void retirer(double montant) {
	        if (montant > 0 && (solde + decouvertAutorise) >= montant) {
	            this.solde -= montant;
	            System.out.println("Retrait de " + montant + " MAD effectué.");
	        } else {
	            System.out.println("Retrait refusé: Solde insuffisant.");
	        }
	    }

	    public void virementVers(CompteBancaire autre, double montant) {
	        if (montant > 0 && (solde + decouvertAutorise) >= montant) {
	            this.retirer(montant);
	            autre.deposer(montant);
	            System.out.println("Virement de " + montant + " MAD réussi.");
	        } else {
	            System.out.println("Virement impossible: montant ou solde insuffisant.");
	        }
	    }

	    public double calculerSoldeAvecInterets() {
	        this.solde += this.solde * tauxInteretAnnuel;
	        return this.solde;
	    }

	    public double calculerSoldeAvecInterets(double bonus) {
	        this.solde += this.solde * (tauxInteretAnnuel + bonus);
	        return this.solde;
	    }

	    public static int getNbComptes() { return nbComptes; }
	    public static double getTauxInteretAnnuel() { return tauxInteretAnnuel; }
	    public static void setTauxInteretAnnuel(double taux) { tauxInteretAnnuel = taux; }
	}


