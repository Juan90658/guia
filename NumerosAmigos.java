import java.util.*;

// Ejercicio 21: Números amigos
public class NumerosAmigos {
    public static int sumaDivisores(int n) {
        int suma = 0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) suma += i;
        }
        return suma;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Primer número: ");
        int n1 = sc.nextInt();
        System.out.print("Segundo número: ");
        int n2 = sc.nextInt();
        if (sumaDivisores(n1) == n2 && sumaDivisores(n2) == n1) {
            System.out.println("Son amigos");
        } else {
            System.out.println("No son amigos");
        }
    }
}
