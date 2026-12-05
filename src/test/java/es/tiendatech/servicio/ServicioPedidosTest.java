package es.tiendatech.servicio;

import es.tiendatech.excepcion.EstadoPedidoInvalidoException;
import es.tiendatech.excepcion.PedidoNoEncontradoException;
import es.tiendatech.excepcion.StockInsuficienteException;
import es.tiendatech.modelo.Cliente;
import es.tiendatech.modelo.EstadoPedido;
import es.tiendatech.modelo.LineaPedido;
import es.tiendatech.modelo.Pedido;
import es.tiendatech.modelo.Producto;
import es.tiendatech.modelo.TipoCliente;
import es.tiendatech.repositorio.InventarioEnMemoria;
import es.tiendatech.repositorio.PedidoRepositorioEnMemoria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ServicioPedidosTest {

    private static final String CODIGO_TEC = "TEC";
    private static final String CODIGO_RAT = "RAT";

    private Producto tec;
    private Producto rat;
    private InventarioEnMemoria inventario;
    private PedidoRepositorioEnMemoria pedidos;
    private CalculadoraDescuentosEIva calculadora;
    private ServicioPedidos servicio;

    @BeforeEach
    void preparar() {
        tec = new Producto(CODIGO_TEC, "Teclado", new BigDecimal("30.00"));
        rat = new Producto(CODIGO_RAT, "Raton", new BigDecimal("15.00"));

        inventario = new InventarioEnMemoria();
        inventario.agregar(CODIGO_TEC, 10);
        inventario.agregar(CODIGO_RAT, 5);

        pedidos = new PedidoRepositorioEnMemoria();
        calculadora = new CalculadoraDescuentosEIva();
        servicio = new ServicioPedidos(pedidos, inventario, calculadora);
    }

    @Test
    void confirmarPedidoConStockSuficienteLoConfirmaYDescuentaStock() {
        Pedido pedido = nuevoPedido("P1", new LineaPedido(tec, 2));
        pedidos.guardar(pedido);

        DesglosePedido desglose = servicio.confirmar("P1");

        assertEquals(new BigDecimal("72.60"), desglose.getTotalFinal());
        assertEquals(EstadoPedido.CONFIRMADO, pedido.getEstado());
        assertEquals(8, inventario.disponible(CODIGO_TEC));
        assertEquals(5, inventario.disponible(CODIGO_RAT));
    }

    @Test
    void confirmarPedidoConDosLineasDeProductosDistintosDescuentaAmbosStocks() {
        Pedido pedido = nuevoPedido("P2",
                new LineaPedido(tec, 1),
                new LineaPedido(rat, 2));
        pedidos.guardar(pedido);

        DesglosePedido desglose = servicio.confirmar("P2");

        assertEquals(new BigDecimal("72.60"), desglose.getTotalFinal());
        assertEquals(EstadoPedido.CONFIRMADO, pedido.getEstado());
        assertEquals(9, inventario.disponible(CODIGO_TEC));
        assertEquals(3, inventario.disponible(CODIGO_RAT));
    }

    @Test
    void confirmarPedidoCuyaSegundaLineaNoTieneStockLanzaExcepcionYNoModificaNingunStock() {
        Pedido pedido = nuevoPedido("P3",
                new LineaPedido(tec, 1),
                new LineaPedido(rat, 10));
        pedidos.guardar(pedido);

        assertThrows(StockInsuficienteException.class, () -> servicio.confirmar("P3"));

        assertEquals(EstadoPedido.NUEVO, pedido.getEstado());
        assertEquals(10, inventario.disponible(CODIGO_TEC));
        assertEquals(5, inventario.disponible(CODIGO_RAT));
    }

    @Test
    void confirmarPedidoConMismoProductoEnDosLineasQueSuperaStockNoModificaInventario() {
        Pedido pedido = nuevoPedido("P4",
                new LineaPedido(tec, 6),
                new LineaPedido(tec, 6));
        pedidos.guardar(pedido);

        assertThrows(StockInsuficienteException.class, () -> servicio.confirmar("P4"));

        assertEquals(EstadoPedido.NUEVO, pedido.getEstado());
        assertEquals(10, inventario.disponible(CODIGO_TEC));
        assertEquals(5, inventario.disponible(CODIGO_RAT));
    }

    @Test
    void confirmarDosVecesElMismoPedidoRechazaLaSegundaYNoVuelveADescontarStock() {
        Pedido pedido = nuevoPedido("P5", new LineaPedido(tec, 1));
        pedidos.guardar(pedido);

        servicio.confirmar("P5");

        assertThrows(EstadoPedidoInvalidoException.class, () -> servicio.confirmar("P5"));

        assertEquals(EstadoPedido.CONFIRMADO, pedido.getEstado());
        assertEquals(9, inventario.disponible(CODIGO_TEC));
        assertEquals(5, inventario.disponible(CODIGO_RAT));
    }

    @Test
    void confirmarPedidoInexistenteLanzaExcepcionYDejaElInventarioIntacto() {
        assertThrows(PedidoNoEncontradoException.class, () -> servicio.confirmar("NO-EXISTE"));

        assertEquals(10, inventario.disponible(CODIGO_TEC));
        assertEquals(5, inventario.disponible(CODIGO_RAT));
    }

    private Pedido nuevoPedido(String id, LineaPedido... lineas) {
        Cliente cliente = new Cliente("C1", "Ana", TipoCliente.ESTANDAR);
        List<LineaPedido> lista = new ArrayList<LineaPedido>();
        for (LineaPedido linea : lineas) {
            lista.add(linea);
        }
        return new Pedido(id, cliente, lista);
    }
}
