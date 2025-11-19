import java.util.*;


class Producto {
    private String nombre;
    private double precio;
    private int cantidad;

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public double getPrecio() { return precio; }
    public int getCantidad() { return cantidad; }
    public String getNombre() { return nombre; }
}

class Inventario {
    private List<Producto> productos = new ArrayList<>();

    public void agregar(Producto p) {
        productos.add(p);
    }

    public Producto buscar(String nombre) {
        return productos.stream().filter(p -> p.getNombre().equals(nombre)).findFirst().orElse(null);
    }

    public double valorTotal() {
        return productos.stream().mapToDouble(p -> p.getPrecio() * p.getCantidad()).sum();
    }
}