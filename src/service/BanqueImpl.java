package service;

import corbaBanque.*;   // Import des classes générées par l'IDL
import java.util.ArrayList;
import java.util.List;

public class BanqueImpl extends IBanqueRemotePOA {

    // Liste locale des comptes gérés par le serveur
    private List<Compte> comptes = new ArrayList<>();

    // === Création d’un compte ===
    @Override
    public void creerCompte(Compte cpte) {
        comptes.add(new Compte(cpte.code, cpte.solde));
        System.out.println(" Compte créé : code = " + cpte.code + ", solde = " + cpte.solde);
    }

    // === Versement sur un compte ===
    @Override
    public void verser(float mt, int code) {
        for (Compte c : comptes) {
            if (c.code == code) {
                c.solde += mt;
                System.out.println("Versement de " + mt + " sur le compte " + code + ". Nouveau solde = " + c.solde);
                return;
            }
        }
        System.out.println(" Compte non trouvé (code = " + code + ")");
    }

    // === Retrait sur un compte ===
    @Override
    public void retirer(float mt, int code) {
        for (Compte c : comptes) {
            if (c.code == code) {
                if (c.solde >= mt) {
                    c.solde -= mt;
                    System.out.println(" Retrait de " + mt + " du compte " + code + ". Nouveau solde = " + c.solde);
                } else {
                    System.out.println(" Solde insuffisant pour le compte " + code);
                }
                return;
            }
        }
        System.out.println(" Compte non trouvé (code = " + code + ")");
    }

    // === Récupérer un compte par code ===
    @Override
    public Compte getCompte(int code) {
        for (Compte c : comptes) {
            if (c.code == code) {
                System.out.println(" Consultation du compte : code = " + c.code + ", solde = " + c.solde);
                return new Compte(c.code, c.solde);
            }
        }
        System.out.println("Aucun compte trouvé pour le code " + code);
        return new Compte(-1, 0);
    }

    // === Récupérer la liste de tous les comptes ===
    @Override
    public Compte[] getComptes() {
        Compte[] tab = new Compte[comptes.size()];
        for (int i = 0; i < comptes.size(); i++) {
            Compte c = comptes.get(i);
            tab[i] = new Compte(c.code, c.solde);
        }
        System.out.println("Liste de tous les comptes consultée (" + comptes.size() + " comptes)");
        return tab;
    }

    // === Conversion Euro → Dinar Tunisien ===
    @Override
    public double conversion(float mt) {
        double taux = 3.3; // Exemple : 1€ = 3.3 DT
        double result = mt * taux;
        System.out.println(" Conversion : " + mt + "€ = " + result + " DT");
        return result;
    }
}
