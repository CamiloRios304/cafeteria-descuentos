package funcional;

/**
 * Interfaz funcional: recibe el total del pedido y devuelve el total final
 * ya con el descuento aplicado. Se implementa con expresiones lambda.
 */
@FunctionalInterface
public interface CalculoDescuento {
    double aplicar(double total);
}
