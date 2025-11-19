import java.util.*;

// Ejercicio 25: Planificador de tareas
class Tarea {
    private String nombre;
    private int prioridad;
    private String estado;

    public Tarea(String nombre, int prioridad) {
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.estado = "pendiente";
    }

    public String getNombre() { return nombre; }
    public int getPrioridad() { return prioridad; }
    public String getEstado() { return estado; }

    public void completar() { this.estado = "completada"; }

    @Override
    public String toString() {
        return nombre + " (prioridad: " + prioridad + ") - " + estado;
    }
}

class Planificador {
    private List<Tarea> tareas = new ArrayList<>();

    public void agregarTarea(Tarea tarea) { tareas.add(tarea); }

    public void completarTarea(String nombre) {
        for (Tarea t : tareas) {
            if (t.getNombre().equals(nombre)) {
                t.completar();
                return;
            }
        }
        System.out.println("Tarea no encontrada: " + nombre);
    }

    public void listarTareas(String estado) {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas.");
            return;
        }
        for (Tarea t : tareas) {
            if (estado == null || t.getEstado().equals(estado)) {
                System.out.println(t);
            }
        }
    }
}

public class Principal {
    public static void main(String[] args) {
        Planificador plan = new Planificador();
        plan.agregarTarea(new Tarea("Estudiar", 1));
        plan.agregarTarea(new Tarea("Comprar", 2));
        System.out.println("=== Todas las tareas ===");
        plan.listarTareas(null); 
        plan.completarTarea("Estudiar");
        System.out.println("\n=== Tareas completadas ===");
        plan.listarTareas("completada");
    }
}