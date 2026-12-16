public class Main {
    public static void main(String[] args) {
        ContoCorrente primoConto = new ContoCorrente(101, 50);
        ContoCorrente secondoConto = new ContoCorrente(102, 60);

        Correntista[] correntisti = {
                new Correntista("Anna", primoConto),
                new Correntista("Luca", primoConto),
                new Correntista("Matteo",primoConto),
                new Correntista("Sara", secondoConto),
                new Correntista("Andrea", secondoConto),
        };

        System.out.printf("Conto %d saldo iniziale %f euro%n",primoConto.getId(), primoConto.getSaldo());
        System.out.printf("Conto %d saldo iniziale %f euro%n",secondoConto.getId(), secondoConto.getSaldo());
        for (Correntista correntista : correntisti) {
            correntista.start();
        }
        for (Correntista correntista : correntisti){
            try {
                correntista.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.printf("Conto %d saldo finale %f euro%n",primoConto.getId(), primoConto.getSaldo());
        System.out.printf("Conto %d saldo finale %f euro%n",secondoConto.getId(), secondoConto.getSaldo());
    }
}