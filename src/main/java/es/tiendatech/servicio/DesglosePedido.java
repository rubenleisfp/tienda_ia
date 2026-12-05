package es.tiendatech.servicio;

import java.math.BigDecimal;

public class DesglosePedido {

    private final BigDecimal subtotal;
    private final BigDecimal descuento;
    private final BigDecimal baseImponible;
    private final BigDecimal iva;
    private final BigDecimal totalFinal;

    public DesglosePedido(BigDecimal subtotal, BigDecimal descuento, BigDecimal baseImponible, BigDecimal iva, BigDecimal totalFinal) {
        this.subtotal = subtotal;
        this.descuento = descuento;
        this.baseImponible = baseImponible;
        this.iva = iva;
        this.totalFinal = totalFinal;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public BigDecimal getDescuento() {
        return descuento;
    }

    public BigDecimal getBaseImponible() {
        return baseImponible;
    }

    public BigDecimal getIva() {
        return iva;
    }

    public BigDecimal getTotalFinal() {
        return totalFinal;
    }
}
