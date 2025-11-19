import java.util.*;

// Ejercicio 23: Simulación de un sistema de colas
public class SistemaColas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Número de clientes: ");
        int num = sc.nextInt();
        Queue<Integer> cola = new LinkedList<>();
        Random rand = new Random();
        int tiempoTotal = 0;
        for (int i = 0; i < num; i++) {
            int atencion = rand.nextInt(10) + 1;
            cola.add(atencion);
            tiempoTotal += atencion;
        }
        int esperaTotal = 0;
        int acum = 0;
        for (int t : cola) {
            esperaTotal += acum;
            acum += t;
        }
        double promEspera = (double) esperaTotal / num;
        System.out.println("Tiempo total espera: " + esperaTotal);
        System.out.println("Promedio espera: " + promEspera);
    }
}