import java.util.*;


public class ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa el número de estudiantes: ");
        int numEst = sc.nextInt();
        List<Double> califs = new ArrayList<>();
        for (int i = 0; i < numEst; i++) {
            System.out.print("Ingresa calificación " + (i+1) + ": ");
            califs.add(sc.nextDouble());
        }
        double prom = califs.stream().mapToDouble(Double::doubleValue).average().orElse(0);
        long arriba = califs.stream().filter(c -> c > prom).count();
        System.out.printf("Promedio: %.2f\n", prom);
        System.out.println("Arriba del promedio: " + arriba);
    }
}