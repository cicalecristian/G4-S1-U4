package ex;

public class Volontario implements Start {

    private final String nome;
    private int eta;
    private String cv;
    private double orario;

    public Volontario(String nome, int eta, String cv, double orario) {
        this.nome = nome;
        this.eta = eta;
        this.cv = cv;
        this.orario = orario;
    }

    @Override
    public void startTurno() {
        System.out.println(nome + " ha iniziato il turno alle: " + orario);
    }

    public void printInfo() {
        System.out.println(this.getClass().getSimpleName());
        System.out.println("questo è l'id: " + this.nome);
        System.out.println("questo è l'età: " + eta);
        System.out.println("questo è il CV: " + this.cv);
        startTurno();
    }
}
