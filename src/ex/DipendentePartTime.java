package ex;

public class DipendentePartTime extends Dipendente {

    private final int oreLavorate;
    private final double pagaOraria;

    public DipendentePartTime(long id, Dipartimento dipartimento, int oreLavorate, double pagaOraria) {
        super(id, dipartimento);
        this.oreLavorate = oreLavorate;
        this.pagaOraria = pagaOraria;
    }

    @Override
    public double calculateSalary() {
        return oreLavorate * pagaOraria;
    }
}
