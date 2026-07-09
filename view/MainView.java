package view;

import java.util.List;
import java.util.Scanner;

import entity.Reservation;
import entity.TypeChambre;

public final class MainView {

    private static Scanner clavier = new Scanner(System.in);

    private MainView() {
    }

    public static void afficherMenu() {
        System.out.println("Que souhaitez-vous faire ?");
        System.out.println("1. Creer une nouvelle reservation");
        System.out.println("2. Afficher toutes les reservations actives (non annulees)");
        System.out.println("3. Annuler une reservation (par son ID)");
        System.out.println("4. Calculer le Chiffre d'Affaires previsionnel");
        System.out.println("5. Afficher la reservation avec le plus long sejour");
        System.out.println("6. Quitter");
    }

    public static int saisirChoix() {
        System.out.print("Votre choix : ");
        int choix = clavier.nextInt();
        clavier.nextLine(); 
        return choix;
    }

    
    private static String saisieChaine(String message) {
        String saisie;
        do {
            System.out.print(message);
            saisie = clavier.nextLine();
            if (saisie.isEmpty()) {
                System.out.println("Ce champ ne peut pas etre vide. Veuillez reessayer.");
            }
        } while (saisie.isEmpty());
        return saisie;
    }

    
    private static int saisieEntier(String message) {
        int valeur;
        do {
            System.out.print(message);
            try {
                valeur = Integer.parseInt(clavier.nextLine());
                return valeur;
            } catch (NumberFormatException e) {
                System.out.println("Veuillez entrer un nombre entier valide.");
                valeur = Integer.MIN_VALUE;
            }
        } while (valeur == Integer.MIN_VALUE);
        return valeur;
    }

    
    private static TypeChambre saisieTypeChambre() {
        TypeChambre typeChambre = null;
        do {
            System.out.print("Type de chambre (STANDARD, CONFORT, SUITE) : ");
            String saisie = clavier.nextLine();
            try {
                typeChambre = TypeChambre.valueOf(saisie.toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Type de chambre invalide. Valeurs possibles : STANDARD, CONFORT, SUITE");
            }
        } while (typeChambre == null);
        return typeChambre;
    }

    
    public static Reservation saisieReservation() {
        String nomClient = saisieChaine("Nom du client : ");
        int numeroChambre = saisieEntier("Numero de chambre : ");
        int nombreNuits = saisieEntier("Nombre de nuits : ");
        TypeChambre typeChambre = saisieTypeChambre();

        return new Reservation(nomClient, numeroChambre, nombreNuits, typeChambre);
    }

    public static void afficherResultatAjout(boolean succes) {
        if (succes) {
            System.out.println("Reservation creee avec succes");
        } else {
            System.out.println("Creation impossible : verifiez que le numero de chambre et le nombre de nuits sont strictement positifs, et que la chambre n'est pas deja occupee");
        }
    }

    
    public static void afficherReservations(List<Reservation> reservations) {
        if (reservations.isEmpty()) {
            System.out.println("Aucune reservation active pour le moment");
            return;
        }

        for (Reservation reservation : reservations) {
            System.out.println(reservation);
        }
    }

    
    public static int saisirIdReservation() {
        return saisieEntier("ID de la reservation a annuler : ");
    }

    public static void afficherResultatAnnulation(boolean succes) {
        if (succes) {
            System.out.println("Reservation annulee avec succes");
        } else {
            System.out.println("Annulation impossible : aucune reservation ne correspond a cet ID");
        }
    }

    public static void afficherChiffreAffaires(double chiffreAffaires) {
        System.out.println("Chiffre d'affaires previsionnel : " + chiffreAffaires + " FCFA");
    }

    public static void afficherSejourLePlusLong(List<Reservation> reservations) {
        if (reservations.isEmpty()) {
            System.out.println("Aucune reservation active pour le moment");
            return;
        }

        System.out.println("Reservation(s) avec le plus long sejour :");
        for (Reservation reservation : reservations) {
            System.out.println(reservation);
        }
    }
}