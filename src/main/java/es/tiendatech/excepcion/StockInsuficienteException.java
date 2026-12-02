package es.tiendatech.excepcion;

public class StockInsuficienteException extends RuntimeException {

    public StockInsuficienteException(String codigo, int pedido, int disponible) {
        super("Stock insuficiente de " + codigo + ": pedido " + pedido + ", disponible " + disponible);
    }
}
