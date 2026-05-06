package Airport;


public class Main {
    public static void main(String[] args) {

        Aeroport depart = new Aeroport(1, "LFW", "lome", "Togo");
        Aeroport arrivee = new Aeroport(2, "CDG", "Paris", "France");

        Avion avion = new Avion(1, "Airbus A320", 180);
        Porte porte = new Porte(1, "B12", "Terminal 2");

        Passager passager = new Passager(
                1,
                "GNOFAM",
                "Glordia",
                "TG12345",
                "glordiagnofam@gmail.com"
        );

        Billet billet = new Billet(
                1,
                "15A",
                "Economique",
                800
        );

        Vol vol = new Vol(
                1,
                "AF450",
                "10/05/2026",
                "11/05/2026",
                "À l'heure",
                avion,
                depart,
                arrivee,
                porte
        );

        passager.afficherInfos();
        billet.afficherBillet();
        avion.afficherAvion();
        depart.afficherAeroport();
        arrivee.afficherAeroport();
        porte.afficherPorte();
        vol.afficherVol();
    }
}