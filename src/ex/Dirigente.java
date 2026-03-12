package ex;

public class Dirigente extends Dipendente {

    private final double stipendio;
    private final double bonus;

    public Dirigente(long id, Dipartimento dipartimento, double stipendio, double bonus) {
        super(id, dipartimento);
        this.stipendio = stipendio;
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return stipendio + bonus + 0.1 * (stipendio + bonus);
    }
}
