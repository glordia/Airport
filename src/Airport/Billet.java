package Airport;

public class Billet {
    private int id;
    private String numeroSiege;
    private String classe;
    private double prix;

    public Billet(int id, String numeroSiege, String classe, double prix) {
        this.id = id;
        this.numeroSiege = numeroSiege;
        this.classe = classe;
        this.prix = prix;
    }

    public void afficherBillet() {
        System.out.println("Billet : siège " + numeroSiege + " | Classe : " + classe);
    }
}