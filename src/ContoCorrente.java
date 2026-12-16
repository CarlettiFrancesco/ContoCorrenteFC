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
    public void preleva(double somma) throws Exception{
        if (somma>this.saldo){
            throw new Exception("Saldo non sufficiente");
        }
        this.saldo-=somma;
    }
    public void deposita(double somma) throws Exception{
        if (somma<0){
            throw new Exception("Non è possibile depositare");
        }
        this.saldo+=somma;
    }
}
