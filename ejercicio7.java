import java.util.*;


public class ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldo = 1000.0;
        while (true) {
            System.out.println("1. Depositar\n2. Retirar\n3. Consultar\n4. Salir");
            int op = sc.nextInt();
            if (op == 1) {
                System.out.print("Monto: ");
                saldo += sc.nextDouble();
            } else if (op == 2) {
                System.out.print("Monto: ");
                double ret = sc.nextDouble();
                if (ret <= saldo) saldo -= ret;
                else System.out.println("Insuficiente");
            } else if (op == 3) {
                System.out.println("Saldo: " + saldo);
            } else if (op == 4) break;
            else System.out.println("Inválido");
        }
    }
}