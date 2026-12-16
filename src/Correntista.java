import java.util.Random;

public class Correntista extends Thread {
    public String nome;
    public ContoCorrente conto;
    public Correntista(String nome, ContoCorrente conto){
        this.nome = nome;
        this.conto = conto;
    }
    public void run(){
        Random r =new Random();
        try {
            conto.preleva(r.nextInt(55));
        } catch (Exception e) {
            System.err.println(e);
        }
        try {
            conto.deposita(r.nextInt(40));
        } catch (Exception e) {
            System.err.println(e);
        }
    }
}
