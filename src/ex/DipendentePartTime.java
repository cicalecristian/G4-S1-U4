package ex;

public class DipendentePartTime extends Dipendente {

    private final int oreLavorate;
    private final double pagaOraria;

    public DipendentePartTime(long id, Dipartimento dipartimento, double orario, int oreLavorate, double pagaOraria) {
        super(id, dipartimento, orario);
        this.oreLavorate = oreLavorate;
        this.pagaOraria = pagaOraria;
    }

    @Override
    public double calculateSalary() {
        return oreLavorate * pagaOraria;
    }

    @Override
    public void startTurno() {
        System.out.println(id + " ha iniziato il turno alle: " + orario);
    }
}
