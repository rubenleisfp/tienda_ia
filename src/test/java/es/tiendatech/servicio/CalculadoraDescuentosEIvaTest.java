package es.tiendatech.servicio;

import es.tiendatech.modelo.Cliente;
import es.tiendatech.modelo.LineaPedido;
import es.tiendatech.modelo.Pedido;
import es.tiendatech.modelo.Producto;
import es.tiendatech.modelo.TipoCliente;
import es.tiendatech.servicio.CalculadoraDescuentosEIva;
import es.tiendatech.servicio.DesglosePedido;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculadoraDescuentosEIvaTest {

    private CalculadoraDescuentosEIva calculadora;

    @BeforeEach
    void preparar() {
        calculadora = new CalculadoraDescuentosEIva();
    }

    @Test
    void casoA_Estandar1999x1_RedondeoIva() {
        Pedido pedido = nuevoPedido("P1", TipoCliente.ESTANDAR, new BigDecimal("19.99"), 1);
        DesglosePedido d = calculadora.calcular(pedido);
        assertDesglose(d, new BigDecimal("19.99"), new BigDecimal("0.00"),
                new BigDecimal("19.99"), new BigDecimal("4.20"), new BigDecimal("24.19"));
    }

    @Test
    void casoB_Premium1999x1_RedondeoDescuento() {
        Pedido pedido = nuevoPedido("P2", TipoCliente.PREMIUM, new BigDecimal("19.99"), 1);
        DesglosePedido d = calculadora.calcular(pedido);
        assertDesglose(d, new BigDecimal("19.99"), new BigDecimal("2.00"),
                new BigDecimal("17.99"), new BigDecimal("3.78"), new BigDecimal("21.77"));
    }

    @Test
    void casoC_Estandar50x4_UmbralExacto() {
        Pedido pedido = nuevoPedido("P3", TipoCliente.ESTANDAR, new BigDecimal("50.00"), 4);
        DesglosePedido d = calculadora.calcular(pedido);
        assertDesglose(d, new BigDecimal("200.00"), new BigDecimal("10.00"),
                new BigDecimal("190.00"), new BigDecimal("39.90"), new BigDecimal("229.90"));
    }

    @Test
    void casoD_Premium50x4_NoAcumulacion() {
        Pedido pedido = nuevoPedido("P4", TipoCliente.PREMIUM, new BigDecimal("50.00"), 4);
        DesglosePedido d = calculadora.calcular(pedido);
        assertDesglose(d, new BigDecimal("200.00"), new BigDecimal("20.00"),
                new BigDecimal("180.00"), new BigDecimal("37.80"), new BigDecimal("217.80"));
    }

    @Test
    void casoE_Estandar19999x1_JustoDebajoUmbral() {
        Pedido pedido = nuevoPedido("P5", TipoCliente.ESTANDAR, new BigDecimal("199.99"), 1);
        DesglosePedido d = calculadora.calcular(pedido);
        assertDesglose(d, new BigDecimal("199.99"), new BigDecimal("0.00"),
                new BigDecimal("199.99"), new BigDecimal("42.00"), new BigDecimal("241.99"));
    }

    @Test
    void casoF_Premium3333x3_RedondeoDescuento() {
        Pedido pedido = nuevoPedido("P6", TipoCliente.PREMIUM, new BigDecimal("33.33"), 3);
        DesglosePedido d = calculadora.calcular(pedido);
        assertDesglose(d, new BigDecimal("99.99"), new BigDecimal("10.00"),
                new BigDecimal("89.99"), new BigDecimal("18.90"), new BigDecimal("108.89"));
    }

    @Test
    void casoG_Estandar4999x4_CasiEnUmbral() {
        Pedido pedido = nuevoPedido("P7", TipoCliente.ESTANDAR, new BigDecimal("49.99"), 4);
        DesglosePedido d = calculadora.calcular(pedido);
        assertDesglose(d, new BigDecimal("199.96"), new BigDecimal("0.00"),
                new BigDecimal("199.96"), new BigDecimal("41.99"), new BigDecimal("241.95"));
    }

    private Pedido nuevoPedido(String id, TipoCliente tipo, BigDecimal precio, int cantidad) {
        Cliente cliente = new Cliente("C1", "Cliente", tipo);
        Producto producto = new Producto("PROD", "Producto", precio);
        List<LineaPedido> lineas = new ArrayList<LineaPedido>();
        lineas.add(new LineaPedido(producto, cantidad));
        return new Pedido(id, cliente, lineas);
    }

    private void assertDesglose(DesglosePedido d, BigDecimal subtotal, BigDecimal descuento,
            BigDecimal base, BigDecimal iva, BigDecimal total) {
        assertEquals(subtotal, d.getSubtotal());
        assertEquals(descuento, d.getDescuento());
        assertEquals(base, d.getBaseImponible());
        assertEquals(iva, d.getIva());
        assertEquals(total, d.getTotalFinal());
    }
}