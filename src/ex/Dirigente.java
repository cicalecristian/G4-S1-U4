package ex;

public class Dirigente extends Dipendente {

    private final double stipendio;
    private final double bonus;

    public Dirigente(long id, Dipartimento dipartimento, double orario, double stipendio, double bonus) {
        super(id, dipartimento, orario);
        this.stipendio = stipendio;
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return stipendio + bonus + 0.1 * (stipendio + bonus);
    }

    @Override
    public void startTurno() {
        System.out.println(id + " ha iniziato il turno alle: " + orario);
    }
}
