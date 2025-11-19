
import java.util.*;

class Estudiante {
    private String nombre;
    private String programa;
    private List<Double> califs;

    public Estudiante(String nombre, String programa, List<Double> califs) {
        this.nombre = nombre;
        this.programa = programa;
     
        this.califs = (califs == null) ? new ArrayList<>() : new ArrayList<>(califs);
    }

    public double calcularPromedio() {
        return califs.stream().mapToDouble(Double::doubleValue).average().orElse(0);
    }

    public boolean aprobo() {
        return calcularPromedio() >= 3.0;
    }

    public String getNombre() { return nombre; }
    public String getPrograma() { return programa; }
    public List<Double> getCalifs() { return Collections.unmodifiableList(califs); }

    @Override
    public String toString() {
        return String.format("Estudiante{nombre=%s, programa=%s, promedio=%.2f}", 
                nombre, programa, calcularPromedio());
    }
}

public class ejercicio14 {
    public static void main(String[] args) {
        List<Double> notas = Arrays.asList(3.5, 2.8, 4.0);
        Estudiante e = new Estudiante("Juan", "Ingeniería", notas);
        System.out.println(e);
        System.out.printf("Aprobó: %b%n", e.aprobo());
    }
}
