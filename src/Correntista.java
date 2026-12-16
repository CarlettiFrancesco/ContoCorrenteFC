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
        conto.preleva(r.nextInt(55));
        conto.deposita(r.nextInt(40));
    }
}
