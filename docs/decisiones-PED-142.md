# PED-142 · Decisiones de corrección

## Causa raíz
`ServicioPedidos.confirmar` descuenta el stock línea a línea dentro del bucle y solo
después valida el estado y confirma el pedido. Si una línea posterior falla (stock
insuficiente) o el pedido ya estaba confirmado, el stock ya se ha modificado y no se
revierte, dejando el inventario descuadrado.

## Plan elegido
Modificar únicamente `ServicioPedidos.confirmar` (más, si acaso, un método privado
auxiliar en la misma clase) para validar antes de mutar:
1. Comprobar que el pedido existe y está en estado `NUEVO` al inicio.
2. Primera pasada: validar que hay stock para la suma de cantidades por producto
   (cubre el mismo producto en varias líneas), sin descontar.
3. Segunda pasada: descontar stock y calcular el total.
4. Confirmar el pedido, guardarlo y devolver el total.

## Qué se ha descartado y por qué
- **Cambiar el cálculo del total:** descartado; es el alcance de PED-143, no de este ticket.
- **Añadir rollback/transacción en `InventarioEnMemoria`:** descartado; modifica una clase
  heredada fuera de la tarea y AGENTS.md exige cambios mínimos sin tocar otras clases.
- **Reformatear o "mejorar" el resto del servicio:** descartado; AGENTS.md prohíbe cambios
  no pedidos.
- **Aislamiento de tests como causa:** descartado; `@BeforeEach` recrea el estado y los
  fallos son coherentes con descuentos parciales, no con contaminación entre tests.
- **Diferencia de escala `BigDecimal`:** descartada; los tests que confirman y comparan el
  total no fallan.

## Comprobación
`mvnw.cmd test`: los 6 tests de `ServicioPedidosTest` deben pasar, incluidos los que ya
pasaban (confirmación normal, dos productos distintos, pedido inexistente).