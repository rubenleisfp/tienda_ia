package es.tiendatech.excepcion;

import es.tiendatech.modelo.EstadoPedido;

public class EstadoPedidoInvalidoException extends RuntimeException {

    public EstadoPedidoInvalidoException(String id, EstadoPedido estado) {
        super("El pedido " + id + " está en estado " + estado);
    }
}
