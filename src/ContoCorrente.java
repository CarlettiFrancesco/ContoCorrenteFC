public class ContoCorrente {
    private int id;
    private double saldo;
    public ContoCorrente(int id, double saldo){
        this.id = id;
        this.saldo = saldo;
    }
    public int getId(){
        return this.id;
    }
    public double getSaldo(){
        return this.saldo;
    }
    public void preleva(double saldo){
        this.saldo-=saldo;
    }
    public void deposita(double saldo){
        this.saldo+=saldo;
    }
}
