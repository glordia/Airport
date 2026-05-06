package Airport;


public class Passager {
    private int id;
    private String nom;
    private String prenom;
    private String passeport;
    private String email;

    public Passager(int id, String nom, String prenom, String passeport, String email) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.passeport = passeport;
        this.email = email;
    }

    public void afficherInfos() {
        System.out.println("Passager : " + nom + " " + prenom);
    }
}