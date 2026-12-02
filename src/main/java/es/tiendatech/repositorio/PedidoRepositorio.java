package es.tiendatech.repositorio;

import es.tiendatech.modelo.Pedido;

public interface PedidoRepositorio {

    void guardar(Pedido pedido);

    /** Devuelve el pedido, o null si no existe. */
    Pedido buscarPorId(String id);
}
