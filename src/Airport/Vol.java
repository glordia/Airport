package Airport;

public class Vol {

    private int id;
    private String numeroVol;
    private String dateDepart;
    private String dateArrivee;
    private String statut;

    private Avion avion;
    private Aeroport aeroportDepart;
    private Aeroport aeroportArrivee;
    private Porte porte;

    public Vol(int id, String numeroVol, String dateDepart,
               String dateArrivee, String statut,
               Avion avion,
               Aeroport aeroportDepart,
               Aeroport aeroportArrivee,
               Porte porte) {

        this.id = id;
        this.numeroVol = numeroVol;
        this.dateDepart = dateDepart;
        this.dateArrivee = dateArrivee;
        this.statut = statut;
        this.avion = avion;
        this.aeroportDepart = aeroportDepart;
        this.aeroportArrivee = aeroportArrivee;
        this.porte = porte;
    }

    public void afficherVol() {
        System.out.println("Vol : " + numeroVol + " | Statut : " + statut);
    }
}