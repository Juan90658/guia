// ...existing code...
import java.util.*;

// Ejercicio 24: Ahorcado básico
public class Ahorcado {
    public static void main(String[] args) {
        String[] palabras = {"java", "programacion", "ejercicio"};
        Random rand = new Random();
        String secreta = palabras[rand.nextInt(palabras.length)].toLowerCase();
        Set<Character> adivinadas = new HashSet<>();
        int intentos = 6;
        Scanner sc = new Scanner(System.in);

        while (intentos > 0) {
            StringBuilder estado = new StringBuilder();
            for (char c : secreta.toCharArray()) {
                estado.append(adivinadas.contains(c) ? c : '_');
            }
            System.out.println("Palabra: " + estado);
            if (!estado.toString().contains("_")) {
                System.out.println("¡Ganaste!");
                break;
            }

            System.out.println("Letras intentadas: " + letrasOrdenadas(adivinadas));
            System.out.print("Ingresa una letra: ");
            String entrada = sc.next().toLowerCase();
            if (entrada.isEmpty()) continue;
            char letra = entrada.charAt(0);
            if (!Character.isLetter(letra)) {
                System.out.println("Por favor ingresa una letra válida.");
                continue;
            }

            if (adivinadas.contains(letra)) {
                System.out.println("Ya adivinaste esa letra.");
                continue;
            }

            adivinadas.add(letra);
            if (secreta.indexOf(letra) >= 0) {
                System.out.println("¡Correcto!");
            } else {
                intentos--;
                System.out.println("Incorrecto. Intentos restantes: " + intentos);
            }
        }

        if (intentos == 0) {
            System.out.println("Perdiste. La palabra era: " + secreta);
        }
        sc.close();
    }

    private static String letrasOrdenadas(Set<Character> set) {
        if (set.isEmpty()) return "[]";
        List<Character> lista = new ArrayList<>(set);
        Collections.sort(lista);
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < lista.size(); i++) {
            sb.append(lista.get(i));
            if (i < lista.size() - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
// ...existing code...