import java.util.*;


public class ejercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Oración: ");
        String oracion = sc.nextLine();
        String[] palabras = oracion.split("\\s+");
        int num = palabras.length;
        double promLong = Arrays.stream(palabras).mapToInt(String::length).average().orElse(0);
        System.out.println("Palabras: " + num);
        System.out.printf("Longitud promedio: %.2f\n", promLong);
    }
}