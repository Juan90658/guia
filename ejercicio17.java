import java.util.*;


class Docente {
    private String nombre;
    public Docente(String nombre) { this.nombre = nombre; }
}

class Estudiante {
    private String nombre;
    public Estudiante(String nombre) { this.nombre = nombre; }
    public String getNombre() { return nombre; }
}

class Curso {
    private String nombre;
    private Docente docente;
    private List<Estudiante> estudiantes = new ArrayList<>();

    public Curso(String nombre, Docente docente) {
        this.nombre = nombre;
        this.docente = docente;
    }

    public void agregarEstudiante(Estudiante e) {
        estudiantes.add(e);
    }

    public void mostrarEstudiantes() {
        estudiantes.forEach(e -> System.out.println(e.getNombre()));
    }
}