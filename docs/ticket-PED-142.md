# PED-142 · Al confirmar pedidos el stock queda mal

**Tipo:** Incidencia (bug) · **Prioridad:** Alta · **Informa:** Almacén y Atención al cliente

## Descripción
Desde la última versión, Almacén detecta que el stock del sistema no coincide con el stock real de las baldas.
Atención al cliente ha localizado dos casos:

- **Pedido P-1007.** Tiene dos líneas: 2 ratones y 3 teclados. Solo quedaban 2 teclados. El sistema devolvió el
  error «Stock insuficiente de TEC», pero **los 2 ratones ya estaban descontados**. El pedido sigue sin confirmar,
  y esos ratones «han desaparecido» del inventario.
- **Pedido P-1012.** Un cliente pulsó dos veces el botón «Confirmar». La segunda vez el sistema dio error de estado
  («el pedido está en estado CONFIRMADO»), pero **el stock se descontó dos veces**.

## Comportamiento esperado
- Si un pedido no se puede confirmar (por falta de stock, porque ya está confirmado o porque no existe), **no cambia nada**:
  ni el stock, ni el estado del pedido.
- Confirmar un pedido solo descuenta el stock una vez.

## Notas
- Puedes reproducir el caso P-1007 ejecutando `es.tiendatech.Main`.
- El código del servicio es heredado: la persona que lo escribió ya no está en la empresa.
- Este ticket **no** cambia cómo se calcula el total del pedido (eso es PED-143).
