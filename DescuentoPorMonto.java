package reglas;

import funcional.CalculoDescuento;

/**
 * Si el total supera el umbral se aplica el porcentaje indicado;
 * si no, el descuento es 0 %. El cálculo se define con una lambda.
 */
public class DescuentoPorMonto implements ReglaDescuento {

    private final String nombre;
    private final CalculoDescuento calculo;

    public DescuentoPorMonto(double umbral, double porcentaje) {
        this.nombre = String.format("%.0f%% si el total supera $%.2f", porcentaje * 100, umbral);
        // Expresión lambda que calcula el descuento final
        this.calculo = total -> total > umbral ? total - (total * porcentaje) : total;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public double aplicar(double total) {
        return calculo.aplicar(total);
    }
}
