// Ejercicio 12: Clase Vehículo
class Vehiculo {
    private String marca;
    private String modelo;
    private int velocidad;

    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidad = 0;
    }

    public void acelerar(int inc) {
        velocidad += inc;
    }

    public void frenar(int dec) {
        velocidad -= dec;
        if (velocidad < 0) velocidad = 0;
    }
}