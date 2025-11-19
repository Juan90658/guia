// Ejercicio 11: Clase Persona
class Persona {
    private String nombre;
    private int edad;
    private String documento;

    public Persona(String nombre, int edad, String documento) {
        this.nombre = nombre;
        this.edad = edad;
        this.documento = documento;
    }

    public boolean esMayorDeEdad() {
        return edad >= 18;
    }
}

public class TestPersona {
    public static void main(String[] args) {
        Persona p = new Persona("Juan", 20, "123");
        System.out.println(p.esMayorDeEdad());
    }
}