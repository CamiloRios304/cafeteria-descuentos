package reglas;

/**
 * Contrato de toda regla de descuento. Nuevas reglas se agregan
 * implementando esta interfaz, sin modificar el código existente (OCP).
 */
public interface ReglaDescuento {

    String getNombre();

    /** Devuelve el total final del pedido después de aplicar la regla. */
    double aplicar(double total);
}
