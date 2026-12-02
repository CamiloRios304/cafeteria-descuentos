package reglas;

/**
 * Ejemplo de extensión: regla nueva agregada sin tocar ninguna clase existente.
 * Descuento fijo en porcentaje sobre el total (p. ej. promoción de estudiantes).
 */
public class DescuentoPorCategoria implements ReglaDescuento {

    private final String nombre;
    private final double porcentaje;

    public DescuentoPorCategoria(String nombre, double porcentaje) {
        this.nombre = nombre;
        this.porcentaje = porcentaje;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public double aplicar(double total) {
        return total - (total * porcentaje);
    }
}
