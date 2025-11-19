// ...existing code...
public class CuentaBancaria {
    private String titular;
    private String numero;
    private double saldo;

    public CuentaBancaria(String titular, String numero) {
        this.titular = titular;
        this.numero = numero;
        this.saldo = 0;
    }

    public void depositar(double monto) {
        saldo += monto;
    }

    public void retirar(double monto) {
        if (monto <= saldo) saldo -= monto;
        else System.out.println("Insuficiente");
    }

    public void mostrarSaldo() {
        System.out.println("Saldo: " + saldo);
    }

    public static void main(String[] args) {
        CuentaBancaria c = new CuentaBancaria("Ana", "1234");
        c.depositar(500);
        c.retirar(200);
        c.mostrarSaldo(); 
    }
}
