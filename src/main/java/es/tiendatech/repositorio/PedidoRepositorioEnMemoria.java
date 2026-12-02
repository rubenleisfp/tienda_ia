package es.tiendatech.repositorio;

import es.tiendatech.modelo.Pedido;

import java.util.HashMap;
import java.util.Map;

public class PedidoRepositorioEnMemoria implements PedidoRepositorio {

    private final Map<String, Pedido> pedidos = new HashMap<String, Pedido>();

    @Override
    public void guardar(Pedido pedido) {
        pedidos.put(pedido.getId(), pedido);
    }

    @Override
    public Pedido buscarPorId(String id) {
        return pedidos.get(id);
    }
}
