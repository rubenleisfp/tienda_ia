# PED-143 · Decisiones de cálculo de descuentos e IVA

## Reglas acordadas con el PO

- Descuentos no acumulables: si el pedido cumple ambas condiciones (cliente PREMIUM y subtotal ≥ 200,00 €), se aplica solo el descuento mayor (10 % PREMIUM).
- Umbral de volumen: el descuento del 5 % por pedido grande se aplica cuando el subtotal es ≥ 200,00 € (inclusive), medido sobre el subtotal antes de descuentos.
- IVA: 21 % sobre la base imponible (subtotal − descuento), para todos los productos y clientes.
- Redondeo: HALF_UP a 2 decimales, aplicado al descuento y al IVA por separado. No se redondea línea a línea.
- Total: base imponible + IVA.
- Identificación PREMIUM: se consulta el atributo `premium` del cliente.
- Guardado: se guarda el desglose completo (subtotal, descuento, base imponible, IVA y total final) en el pedido al confirmar.
- Importes cero: si el subtotal es cero, no se aplican descuentos ni IVA (totales cero).
- Recalculo: al confirmar se recalcula el total siempre desde cero, sin respetar ningún total asignado previamente al pedido.

## Comprobación

`mvnw.cmd test`: los tests de `ServicioPedidosTest` deben pasar, incluyendo los nuevos casos de cálculo de descuentos e IVA.