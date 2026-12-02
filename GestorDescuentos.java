package reglas;

import java.util.ArrayList;
import java.util.List;

/**
 * Lógica de negocio (modelo). No conoce la interfaz gráfica.
 * Aplica todas las reglas registradas y conserva el mejor precio para el cliente.
 */
public class GestorDescuentos {

    private final List<ReglaDescuento> reglas = new ArrayList<>();

    public void registrar(ReglaDescuento regla) {
        reglas.add(regla);
    }

    public ReglaDescuento mejorRegla(double total) {
        ReglaDescuento mejor = null;
        double menor = total;
        for (ReglaDescuento regla : reglas) {
            double resultado = regla.aplicar(total);
            if (resultado < menor) {
                menor = resultado;
                mejor = regla;
            }
        }
        return mejor;
    }

    public double totalFinal(double total) {
        ReglaDescuento mejor = mejorRegla(total);
        return mejor == null ? total : mejor.aplicar(total);
    }
}
