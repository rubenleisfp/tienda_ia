package es.tiendatech.servicio;

import es.tiendatech.excepcion.PedidoNoEncontradoException;
import es.tiendatech.modelo.LineaPedido;
import es.tiendatech.modelo.Pedido;
import es.tiendatech.repositorio.InventarioStock;
import es.tiendatech.repositorio.PedidoRepositorio;

import java.math.BigDecimal;

/**
 * Servicio de pedidos (código heredado, escrito por el equipo anterior).
 */
public class ServicioPedidos {

    private final PedidoRepositorio pedidos;
    private final InventarioStock inventario;

    public ServicioPedidos(PedidoRepositorio pedidos, InventarioStock inventario) {
        this.pedidos = pedidos;
        this.inventario = inventario;
    }

    /** Confirma un pedido: descuenta el stock y guarda el total. */
    public BigDecimal confirmar(String pedidoId) {
        Pedido pedido = pedidos.buscarPorId(pedidoId);
        if (pedido == null) {
            throw new PedidoNoEncontradoException(pedidoId);
        }

        BigDecimal total = BigDecimal.ZERO;
        for (LineaPedido linea : pedido.getLineas()) {
            inventario.descontar(linea.getProducto().getCodigo(), linea.getCantidad());
            total = total.add(linea.subtotal());
        }

        pedido.confirmar(total);
        pedidos.guardar(pedido);
        return total;
    }
}
