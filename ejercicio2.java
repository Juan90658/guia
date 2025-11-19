import java.util.*;


public class ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa el número de términos: ");
        int n = sc.nextInt();
        int a = 0, b = 1;
        List<Integer> fib = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            fib.add(a);
            int temp = a;
            a = b;
            b = temp + b;
        }
        System.out.println("Serie de Fibonacci: " + fib);
    }
}