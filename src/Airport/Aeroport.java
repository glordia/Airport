package Airport;

public class Aeroport {
    private int id;
    private String nom;
    private String ville;
    private String pays;

    public Aeroport(int id, String nom, String ville, String pays) {
        this.id = id;
        this.nom = nom;
        this.ville = ville;
        this.pays = pays;
    }

    public void afficherAeroport() {
        System.out.println("Aéroport : " + nom + " - " + ville);
    }
}