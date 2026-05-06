package Airport;

public class Porte {
    private int id;
    private String numero;
    private String terminal;

    public Porte(int id, String numero, String terminal) {
        this.id = id;
        this.numero = numero;
        this.terminal = terminal;
    }

    public void afficherPorte() {
        System.out.println("Porte : " + numero);
    }
}