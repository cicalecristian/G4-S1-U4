import ex.*;

public class Main {
    static void main(String[] args) {

        Dipendente d1 = new DipendenteFullTime(2820182, Dipartimento.PRODUZIONE, 3000);
        Dipendente d2 = new DipendentePartTime(2873990, Dipartimento.AMMINISTRAZIONE, 40, 10);
        Dipendente d3 = new Dirigente(2838300, Dipartimento.VENDITE, 1400, 2);

        Dipendente[] dipendentes = {d1, d2, d3};

        for (Dipendente dipendente : dipendentes) {
            dipendente.printInfo();
            System.out.println(" ");
        }
    }
}
