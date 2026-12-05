package es.tiendatech.servicio;

import es.tiendatech.excepcion.EstadoPedidoInvalidoException;
import es.tiendatech.excepcion.PedidoNoEncontradoException;
import es.tiendatech.excepcion.StockInsuficienteException;
import es.tiendatech.modelo.EstadoPedido;
import es.tiendatech.modelo.LineaPedido;
import es.tiendatech.modelo.Pedido;
import es.tiendatech.repositorio.InventarioStock;
import es.tiendatech.repositorio.PedidoRepositorio;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * Servicio de pedidos (código heredado, escrito por el equipo anterior).
 */
public class ServicioPedidos {

    private final PedidoRepositorio pedidos;
    private final InventarioStock inventario;
    private final CalculadoraDescuentosEIva calculadora;

    public ServicioPedidos(PedidoRepositorio pedidos, InventarioStock inventario, CalculadoraDescuentosEIva calculadora) {
        this.pedidos = pedidos;
        this.inventario = inventario;
        this.calculadora = calculadora;
    }

    /** Confirma un pedido: calcula descuento e IVA, descuenta el stock y guarda el desglose. */
    public DesglosePedido confirmar(String pedidoId) {
        Pedido pedido = pedidos.buscarPorId(pedidoId);
        if (pedido == null) {
            throw new PedidoNoEncontradoException(pedidoId);
        }

        if (pedido.getEstado() != EstadoPedido.NUEVO) {
            throw new EstadoPedidoInvalidoException(pedidoId, pedido.getEstado());
        }

        Map<String, Integer> cantidadesPorProducto = new HashMap<String, Integer>();
        for (LineaPedido linea : pedido.getLineas()) {
            String codigo = linea.getProducto().getCodigo();
            Integer cantidadActual = cantidadesPorProducto.get(codigo);
            if (cantidadActual == null) {
                cantidadActual = 0;
            }
            cantidadesPorProducto.put(codigo, cantidadActual + linea.getCantidad());
        }

        for (String codigo : cantidadesPorProducto.keySet()) {
            Integer cantidadSolicitada = cantidadesPorProducto.get(codigo);
            int disponible = inventario.disponible(codigo);
            if (disponible < cantidadSolicitada) {
                throw new StockInsuficienteException(codigo, cantidadSolicitada, disponible);
            }
        }

        DesglosePedido desglose = calculadora.calcular(pedido);

        for (LineaPedido linea : pedido.getLineas()) {
            inventario.descontar(linea.getProducto().getCodigo(), linea.getCantidad());
        }

        pedido.confirmar(desglose);
        pedidos.guardar(pedido);
        return desglose;
    }
}
