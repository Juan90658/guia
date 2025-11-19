import java.util.*;


public class ejercicio5 {
    public static void main(String[] args) {
        Random rand = new Random();
        int secreto = rand.nextInt(50) + 1;
        Scanner sc = new Scanner(System.in);
        int adiv;
        do {
            System.out.print("Adivina (1-50): ");
            adiv = sc.nextInt();
            if (adiv < secreto) System.out.println("Más alto");
            else if (adiv > secreto) System.out.println("Más bajo");
        } while (adiv != secreto);
        System.out.println("¡Acertaste!");
    }
}