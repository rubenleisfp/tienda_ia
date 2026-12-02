package es.tiendatech.repositorio;

import es.tiendatech.excepcion.StockInsuficienteException;

import java.util.HashMap;
import java.util.Map;

public class InventarioEnMemoria implements InventarioStock {

    private final Map<String, Integer> stock = new HashMap<String, Integer>();

    public void agregar(String codigoProducto, int cantidad) {
        stock.put(codigoProducto, disponible(codigoProducto) + cantidad);
    }

    @Override
    public int disponible(String codigoProducto) {
        Integer unidades = stock.get(codigoProducto);
        return unidades == null ? 0 : unidades;
    }

    @Override
    public void descontar(String codigoProducto, int cantidad) {
        int disponible = disponible(codigoProducto);
        if (cantidad > disponible) {
            throw new StockInsuficienteException(codigoProducto, cantidad, disponible);
        }
        stock.put(codigoProducto, disponible - cantidad);
    }
}
