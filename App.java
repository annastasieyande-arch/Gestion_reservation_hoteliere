import service.ReservationService;
import view.MainView;

public class App {

    public static void main(String[] args) {
        int choix;

        do {
            MainView.afficherMenu();
            choix = MainView.saisirChoix();

            switch (choix) {
                case 1:
                    var reservation = MainView.saisieReservation();
                    var succes = ReservationService.addReservation(reservation);
                    MainView.afficherResultatAjout(succes);
                    break;

                case 2:
                    var reservationsActives = ReservationService.getReservationsActives();
                    MainView.afficherReservations(reservationsActives);
                    break;

                case 3:
                    var id = MainView.saisirIdReservation();
                    try {
                        var resultatAnnulation = ReservationService.annulerReservation(id);
                        MainView.afficherResultatAnnulation(resultatAnnulation);
                    } catch (IllegalArgumentException e) {
                        MainView.afficherResultatAnnulation(false);
                    }
                    break;

                case 4:
                    var chiffreAffaires = ReservationService.getChiffreAffairesPrevisionnel();
                    MainView.afficherChiffreAffaires(chiffreAffaires);
                    break;

                case 5:
                    var sejourLePlusLong = ReservationService.getSejourLePlusLong();
                    MainView.afficherSejourLePlusLong(sejourLePlusLong);
                    break;

                case 6:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide");
                    break;
            }

        } while (choix != 6);
    }
}
