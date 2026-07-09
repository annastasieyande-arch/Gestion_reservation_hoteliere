package entity;

public class Reservation {
    private int id;
    private String nomClient;
    private int numeroChambre;
    private int nombreNuits;
    private TypeChambre typeChambre;
    private StatutReservation statut;

    public Reservation() {
    }

    
    public Reservation(String nomClient, int numeroChambre, int nombreNuits, TypeChambre typeChambre) {
        this.nomClient = nomClient;
        this.numeroChambre = numeroChambre;
        this.nombreNuits = nombreNuits;
        this.typeChambre = typeChambre;
        this.statut = StatutReservation.VALIDEE;
    }

    public Reservation(int id, String nomClient, int numeroChambre, int nombreNuits, TypeChambre typeChambre,
            StatutReservation statut) {
        this.id = id;
        this.nomClient = nomClient;
        this.numeroChambre = numeroChambre;
        this.nombreNuits = nombreNuits;
        this.typeChambre = typeChambre;
        this.statut = statut;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomClient() {
        return nomClient;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public int getNumeroChambre() {
        return numeroChambre;
    }

    public void setNumeroChambre(int numeroChambre) {
        this.numeroChambre = numeroChambre;
    }

    public int getNombreNuits() {
        return nombreNuits;
    }

    public void setNombreNuits(int nombreNuits) {
        this.nombreNuits = nombreNuits;
    }

    public TypeChambre getTypeChambre() {
        return typeChambre;
    }

    public void setTypeChambre(TypeChambre typeChambre) {
        this.typeChambre = typeChambre;
    }

    public StatutReservation getStatut() {
        return statut;
    }

    public void setStatut(StatutReservation statut) {
        this.statut = statut;
    }

    @Override
    public String toString() {
        return "Reservation [id=" + id + ", nomClient=" + nomClient + ", numeroChambre=" + numeroChambre
                + ", nombreNuits=" + nombreNuits + ", typeChambre=" + typeChambre + ", statut=" + statut + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + id;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Reservation other = (Reservation) obj;
        return id == other.id;
    }
}
