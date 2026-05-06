package Airport;

public class Avion {
    private int id;
    private String modele;
    private int capacite;

    public Avion(int id, String modele, int capacite) {
        this.id = id;
        this.modele = modele;
        this.capacite = capacite;
    }

    public void afficherAvion() {
        System.out.println("Avion : " + modele);
    }
}