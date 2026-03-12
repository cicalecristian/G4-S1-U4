package ex;

public class DipendenteFullTime extends Dipendente {

    private final double stipendio;

    public DipendenteFullTime(long id, Dipartimento dipartimento, double orario, double stipendio) {
        super(id, dipartimento, orario);
        this.stipendio = stipendio;
    }

    @Override
    public double calculateSalary() {
        return stipendio;
    }

    @Override
    public void startTurno() {
        System.out.println(id + " ha iniziato il turno alle: " + orario);
    }
}
