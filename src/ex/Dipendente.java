package ex;

public abstract class Dipendente implements Start {
    protected final long id;
    private final Dipartimento dipartimento;
    protected double orario;

    public Dipendente(long id, Dipartimento dipartimento, double orario) {
        this.id = id;
        this.dipartimento = dipartimento;
        this.orario = orario;
    }

    public abstract double calculateSalary();

    public abstract void startTurno();

    public void printInfo() {
        System.out.println(this.getClass().getSimpleName());
        System.out.println("questo è l'id: " + this.id);
        System.out.println("questo è lo stipendio: " + calculateSalary());
        System.out.println("questo è il dipartimento: " + this.dipartimento);
        startTurno();
    }
}