import java.util.*;


public class ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Cantidad de números: ");
        int n = sc.nextInt();
        List<Double> nums = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Número " + (i+1) + ": ");
            nums.add(sc.nextDouble());
        }
        double max = Collections.max(nums);
        double min = Collections.min(nums);
        System.out.println("Máx: " + max + ", Mín: " + min);
    }
}