// Ejercicio 18: Polimorfismo – Figuras Geométricas
abstract class Figura {
    public abstract double calcularArea();
}

class Cuadrado extends Figura {
    private double lado;
    public Cuadrado(double lado) { this.lado = lado; }
    @Override
    public double calcularArea() { return lado * lado; }
}

class Circulo extends Figura {
    private double radio;
    public Circulo(double radio) { this.radio = radio; }
    @Override
    public double calcularArea() { return Math.PI * radio * radio; }
}

class Triangulo extends Figura {
    private double base, altura;
    public Triangulo(double base, double altura) { this.base = base; this.altura = altura; }
    @Override
    public double calcularArea() { return (base * altura) / 2; }
}