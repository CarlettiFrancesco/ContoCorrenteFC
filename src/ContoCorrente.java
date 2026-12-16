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
    public synchronized double getSaldo(){
        return this.saldo;
    }
    public synchronized void preleva(double somma) throws Exception{
        if (somma>this.saldo){
            throw new Exception("Saldo non sufficiente");
        }
        this.saldo-=somma;
    }
    public synchronized void deposita(double somma) throws Exception{
        if (somma<0){
            throw new Exception("Non è possibile depositare");
        }
        this.saldo+=somma;
    }
}
