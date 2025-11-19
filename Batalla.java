// Ejercicio 19: Juego de Personajes
class Personaje {
    private String nombre;
    private int vida;
    private int poder;

    public Personaje(String nombre, int vida, int poder) {
        this.nombre = nombre;
        this.vida = vida;
        this.poder = poder;
    }

    public void atacar(Personaje otro) {
        otro.vida -= poder;
        if (otro.vida < 0) otro.vida = 0;
    }

    public int getVida() { return vida; }
    public String getNombre() { return nombre; }
}

public class Batalla {
    public static void main(String[] args) {
        Personaje p1 = new Personaje("Héroe", 100, 20);
        Personaje p2 = new Personaje("Villano", 80, 15);
        while (p1.getVida() > 0 && p2.getVida() > 0) {
            p1.atacar(p2);
            if (p2.getVida() > 0) p2.atacar(p1);
        }
        System.out.println(p1.getNombre() + " vida: " + p1.getVida() + ", " + p2.getNombre() + " vida: " + p2.getVida());
    }
}