public class Conta {

    private double saldo;

    public Conta(double saldo) {
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void sacar(double valor) {
        saldo = saldo - valor;
    }

    public void devolver(double valor) {
        saldo = saldo + valor;
    }
}