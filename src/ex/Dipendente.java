package ex;

public abstract class Dipendente {
    private final long id;
    private Dipartimento dipartimento;

    public Dipendente(long id, Dipartimento dipartimento) {
        this.id = id;
        this.dipartimento = dipartimento;
    }

    public long getId() {
        return this.id;
    }

    public Dipartimento getDipartimento() {
        return dipartimento;
    }

    public void setDipartimento(Dipartimento dipartimento) {
        this.dipartimento = dipartimento;
    }

    public abstract double calculateSalary();

    public void printInfo() {
        System.out.println(this.getClass().getSimpleName());
        System.out.println("questo è l'id: " + this.id);
        System.out.println("questo è lo stipendio: " + calculateSalary());
        System.out.println("questo è il dipartimento: " + this.dipartimento);
    }
}