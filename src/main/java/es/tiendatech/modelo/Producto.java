package es.tiendatech.modelo;

import java.math.BigDecimal;

public class Producto {

    private final String codigo;
    private final String nombre;
    private final BigDecimal precio;

    public Producto(String codigo, String nombre, BigDecimal precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public BigDecimal getPrecio() { return precio; }
}
