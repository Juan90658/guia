import java.util.*;


public class ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Contraseña: ");
        String pass = sc.nextLine();
        boolean largo = pass.length() >= 8;
        boolean mayus = pass.chars().anyMatch(Character::isUpperCase);
        boolean minus = pass.chars().anyMatch(Character::isLowerCase);
        boolean num = pass.chars().anyMatch(Character::isDigit);
        if (largo && mayus && minus && num) {
            System.out.println("Segura");
        } else {
            System.out.println("No cumple");
        }
    }
}