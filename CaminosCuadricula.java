
import java.util.*;
import java.math.BigInteger;

public class CaminosCuadricula {
  
    public static BigInteger caminos(int n, int m) {
        if (n <= 0 || m <= 0) throw new IllegalArgumentException("n y m deben ser >= 1");
        int N = n + m - 2;
        int k = Math.min(n - 1, m - 1);
        BigInteger res = BigInteger.ONE;
        for (int i = 1; i <= k; i++) {
            res = res.multiply(BigInteger.valueOf(N - k + i))
                     .divide(BigInteger.valueOf(i));
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("N: ");
            int n = sc.nextInt();
            System.out.print("M: ");
            int m = sc.nextInt();
            if (n <= 0 || m <= 0) {
                System.out.println("N y M deben ser enteros positivos.");
                return;
            }
            System.out.println("Caminos: " + caminos(n, m));
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Introduce números enteros.");
        } finally {
            sc.close();
        }
    }
}
