import ex.*;

public class Main {
    static void main(String[] args) {

        Dipendente d1 = new DipendenteFullTime(2820182, Dipartimento.PRODUZIONE, 8.00, 3000);
        Dipendente d2 = new DipendentePartTime(2873990, Dipartimento.AMMINISTRAZIONE, 15.00, 40, 10);
        Dipendente d3 = new Dirigente(2838300, Dipartimento.VENDITE, 12.00, 1400, 2);

        Volontario v1 = new Volontario("Cristian", 20, "Web Developer", 9.00);
        Volontario v2 = new Volontario("Alessandro", 22, "Web Designer", 12.00);
        Volontario v3 = new Volontario("Cristian", 20, "Web Developer - Back End", 10.00);


        Start[] persone = {d1, d2, d3, v1, v2, v3};

        for (Start p : persone) {
            p.startTurno();
            System.out.println(" ");
        }
    }
}
