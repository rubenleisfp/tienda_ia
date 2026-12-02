# PED-143 · El total del pedido debe incluir descuentos e IVA

**Tipo:** Funcionalidad · **Prioridad:** Media · **Informa:** Dirección comercial

## Descripción
Ahora mismo el total de un pedido es la suma de sus líneas. Dirección comercial quiere que el total refleje:

- Los clientes **PREMIUM** tienen un 10 % de descuento.
- Los pedidos grandes (de más de 200 €) tienen un 5 % de descuento.
- Al total hay que añadirle el IVA.
- Al confirmar un pedido, el sistema debe devolver el **desglose** (subtotal, descuento, base imponible, IVA y total)
  y guardar el total final en el pedido.

## Notas
- Este ticket está **incompleto a propósito**: antes de programar hay que detectar qué falta por decidir y preguntar
  al Product Owner.
- Hay que hacerlo sin romper lo arreglado en PED-142.
