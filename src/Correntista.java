import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class Correntista extends Thread {
    public String nome;
    public ContoCorrente conto;

    public Correntista(String nome, ContoCorrente conto) {
        this.nome = nome;
        this.conto = conto;
    }

    public void run() {
        FileWriter file = null;
        BufferedWriter storico = null;
        try {
            Random r = new Random();
            file = new FileWriter("Storico_" + this.nome + ".txt");
            storico = new BufferedWriter(file);
            try {
                double prelievo = r.nextInt(55);
                conto.preleva(prelievo);
                storico.write("Prelievo di:" + prelievo + "\n");
            } catch (Exception e) {
                System.err.println(e);
            }
            try {
                double deposita = r.nextInt(40);
                conto.deposita(deposita);
                storico.write("Deposito di:" + deposita);
            } catch (Exception e) {
                System.err.println(e);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (storico != null) {
                    storico.close();
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            try {
                if (file != null) {
                    file.close();
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

    }
}
