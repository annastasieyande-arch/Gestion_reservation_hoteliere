package service;

import java.util.ArrayList;
import java.util.List;

import entity.Reservation;
import entity.StatutReservation;
import entity.TypeChambre;

public final class ReservationService {

    private static List<Reservation> collection = new ArrayList<Reservation>();

    private static int prochainId = 1;

    private ReservationService() {
    }

    public static boolean addReservation(Reservation reservation) {
        if (reservation.getNumeroChambre() <= 0) {
            return false;
        }
        if (reservation.getNombreNuits() <= 0) {
            return false;
        }
        if (chambreEstOccupee(reservation.getNumeroChambre())) {
            return false;
        }

        reservation.setId(prochainId);
        prochainId++;
        reservation.setStatut(StatutReservation.VALIDEE);

        collection.add(reservation);
        return true;
    }

    
    private static boolean chambreEstOccupee(int numeroChambre) {
        for (Reservation reservation : collection) {
            if (reservation.getStatut() == StatutReservation.VALIDEE
                    && reservation.getNumeroChambre() == numeroChambre) {
                return true;
            }
        }
        return false;
    }

    // RG1 : ne retourne que les reservations dont le statut est VALIDEE
    public static List<Reservation> getReservationsActives() {
        List<Reservation> actives = new ArrayList<Reservation>();
        for (Reservation reservation : collection) {
            if (reservation.getStatut() == StatutReservation.VALIDEE) {
                actives.add(reservation);
            }
        }
        return actives;
    }

   
    public static boolean annulerReservation(int id) {
        for (Reservation reservation : collection) {
            if (reservation.getId() == id) {
                reservation.setStatut(StatutReservation.ANNULEE);
                return true;
            }
        }
        throw new IllegalArgumentException("Aucune reservation trouvee avec l'id " + id);
    }


    public static double getChiffreAffairesPrevisionnel() {
        double total = 0;
        for (Reservation reservation : collection) {
            if (reservation.getStatut() == StatutReservation.VALIDEE) {
                total += getPrixParNuit(reservation.getTypeChambre()) * reservation.getNombreNuits();
            }
        }
        return total;
    }

    
    private static double getPrixParNuit(TypeChambre typeChambre) {
        switch (typeChambre) {
            case STANDARD:
                return 20000;
            case CONFORT:
                return 50000;
            case SUITE:
                return 100000;
            default:
                return 0;
        }
    }

    
    public static List<Reservation> getSejourLePlusLong() {
        List<Reservation> resultat = new ArrayList<Reservation>();
        List<Reservation> actives = getReservationsActives();

        if (actives.isEmpty()) {
            return resultat;
        }

        int nuitsMax = actives.get(0).getNombreNuits();
        for (Reservation reservation : actives) {
            if (reservation.getNombreNuits() > nuitsMax) {
                nuitsMax = reservation.getNombreNuits();
            }
        }

        for (Reservation reservation : actives) {
            if (reservation.getNombreNuits() == nuitsMax) {
                resultat.add(reservation);
            }
        }

        return resultat;
    }
}
