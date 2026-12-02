package es.tiendatech.repositorio;

public interface InventarioStock {

    int disponible(String codigoProducto);

    /** Resta unidades. Lanza StockInsuficienteException si no hay suficientes. */
    void descontar(String codigoProducto, int cantidad);
}
