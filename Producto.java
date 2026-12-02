package modelo;

import java.util.Locale;

/**
 * Clase base abstracta de todo lo que se vende en la cafetería.
 * Las subclases concretas especializan la categoría (polimorfismo).
 */
public abstract class Producto {

    private final String nombre;
    private final double precio;

    protected Producto(String nombre, double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    /** Cada tipo de producto define su propia categoría. */
    public abstract String getCategoria();

    public String describir() {
        return String.format(Locale.US, "%s [%s] - $%.2f", nombre, getCategoria(), precio);
    }
}
