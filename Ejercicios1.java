import java.util.*;

public class Ejercicios1 {

   
    public static boolean esPrimo(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa el inicio del rango: ");
        int inicio = sc.nextInt();
        System.out.print("Ingresa el fin del rango: ");
        int fin = sc.nextInt();
        List<Integer> primos = new ArrayList<>();
        for (int num = inicio; num <= fin; num++) {
            if (esPrimo(num)) primos.add(num);
        }
        System.out.println("Números primos en el rango: " + primos);
    }
}