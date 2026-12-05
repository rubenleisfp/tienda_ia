package es.tiendatech.servicio;

import es.tiendatech.modelo.Pedido;
import es.tiendatech.modelo.TipoCliente;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculadoraDescuentosEIva {

    private static final BigDecimal DESCUENTO_PREMIUM = new BigDecimal("0.10");
    private static final BigDecimal DESCUENTO_VOLUMEN = new BigDecimal("0.05");
    private static final BigDecimal UMBRAL_VOLUMEN = new BigDecimal("200.00");
    private static final BigDecimal IVA = new BigDecimal("0.21");

    public DesglosePedido calcular(Pedido pedido) {
        BigDecimal subtotal = pedido.subtotal();

        BigDecimal descuento;
        if (pedido.getCliente().getTipo() == TipoCliente.PREMIUM) {
            descuento = subtotal.multiply(DESCUENTO_PREMIUM).setScale(2, RoundingMode.HALF_UP);
        } else if (subtotal.compareTo(UMBRAL_VOLUMEN) >= 0) {
            descuento = subtotal.multiply(DESCUENTO_VOLUMEN).setScale(2, RoundingMode.HALF_UP);
        } else {
            descuento = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }

        BigDecimal baseImponible = subtotal.subtract(descuento);
        BigDecimal iva = baseImponible.multiply(IVA).setScale(2, RoundingMode.HALF_UP);
        BigDecimal totalFinal = baseImponible.add(iva);

        return new DesglosePedido(subtotal, descuento, baseImponible, iva, totalFinal);
    }
}
