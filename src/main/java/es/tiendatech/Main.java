package es.tiendatech;

import es.tiendatech.excepcion.StockInsuficienteException;
import es.tiendatech.modelo.Cliente;
import es.tiendatech.modelo.LineaPedido;
import es.tiendatech.modelo.Pedido;
import es.tiendatech.modelo.Producto;
import es.tiendatech.modelo.TipoCliente;
import es.tiendatech.repositorio.InventarioEnMemoria;
import es.tiendatech.repositorio.PedidoRepositorioEnMemoria;
import es.tiendatech.servicio.CalculadoraDescuentosEIva;
import es.tiendatech.servicio.ServicioPedidos;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Pequeña demo para probar a mano el servicio. No forma parte de la solución del ticket.
 */
public class Main {

    public static void main(String[] args) {
        Producto teclado = new Producto("TEC", "Teclado", new BigDecimal("30.00"));
        Producto raton = new Producto("RAT", "Ratón", new BigDecimal("15.00"));

        InventarioEnMemoria inventario = new InventarioEnMemoria();
        inventario.agregar("TEC", 2);
        inventario.agregar("RAT", 5);

        PedidoRepositorioEnMemoria pedidos = new PedidoRepositorioEnMemoria();
        ServicioPedidos servicio = new ServicioPedidos(pedidos, inventario, new CalculadoraDescuentosEIva());

        Cliente ana = new Cliente("C1", "Ana", TipoCliente.ESTANDAR);
        List<LineaPedido> lineas = new ArrayList<LineaPedido>();
        lineas.add(new LineaPedido(raton, 2));
        lineas.add(new LineaPedido(teclado, 3)); // solo hay 2 teclados
        pedidos.guardar(new Pedido("P-1007", ana, lineas));

        System.out.println("Antes:   ratones=" + inventario.disponible("RAT")
                + ", teclados=" + inventario.disponible("TEC"));
        try {
            servicio.confirmar("P-1007");
        } catch (StockInsuficienteException e) {
            System.out.println("Error:   " + e.getMessage());
        }
        System.out.println("Después: ratones=" + inventario.disponible("RAT")
                + ", teclados=" + inventario.disponible("TEC"));
    }
}
