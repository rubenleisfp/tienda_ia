package es.tiendatech.modelo;

import es.tiendatech.excepcion.EstadoPedidoInvalidoException;
import es.tiendatech.servicio.DesglosePedido;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pedido {

    private final String id;
    private final Cliente cliente;
    private final List<LineaPedido> lineas;
    private EstadoPedido estado = EstadoPedido.NUEVO;
    private BigDecimal total;
    private BigDecimal subtotal;
    private BigDecimal descuento;
    private BigDecimal baseImponible;
    private BigDecimal iva;
    private BigDecimal totalFinal;

    public Pedido(String id, Cliente cliente, List<LineaPedido> lineas) {
        if (lineas == null || lineas.isEmpty()) {
            throw new IllegalArgumentException("Un pedido necesita al menos una línea");
        }
        this.id = id;
        this.cliente = cliente;
        this.lineas = new ArrayList<LineaPedido>(lineas);
    }

    public String getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public List<LineaPedido> getLineas() { return Collections.unmodifiableList(lineas); }
    public EstadoPedido getEstado() { return estado; }
    public BigDecimal getTotal() { return total; }
    public BigDecimal getSubtotal() { return subtotal; }
    public BigDecimal getDescuento() { return descuento; }
    public BigDecimal getBaseImponible() { return baseImponible; }
    public BigDecimal getIva() { return iva; }
    public BigDecimal getTotalFinal() { return totalFinal; }

    public BigDecimal subtotal() {
        BigDecimal suma = BigDecimal.ZERO;
        for (LineaPedido linea : lineas) {
            suma = suma.add(linea.subtotal());
        }
        return suma;
    }

    public void confirmar(DesglosePedido desglose) {
        if (estado != EstadoPedido.NUEVO) {
            throw new EstadoPedidoInvalidoException(id, estado);
        }
        this.subtotal = desglose.getSubtotal();
        this.descuento = desglose.getDescuento();
        this.baseImponible = desglose.getBaseImponible();
        this.iva = desglose.getIva();
        this.totalFinal = desglose.getTotalFinal();
        this.total = desglose.getTotalFinal();
        this.estado = EstadoPedido.CONFIRMADO;
    }
}
