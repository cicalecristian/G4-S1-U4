package ex;

public class DipendenteFullTime extends Dipendente {

    private final double stipendio;

    public DipendenteFullTime(long id, Dipartimento dipartimento, double stipendio) {
        super(id, dipartimento);
        this.stipendio = stipendio;
    }

    @Override
    public double calculateSalary() {
        return stipendio;
    }
}
