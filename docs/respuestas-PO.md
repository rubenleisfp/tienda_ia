# Respuestas del Product Owner a PED-143

> **No abras este fichero hasta haber escrito tu propia lista de dudas** (Fase 5, paso 1).
> Las respuestas están ordenadas por tema. Si tenías una duda que no está aquí, el PO contesta
> «lo que sea más sencillo y razonable; apúntalo en `docs/decisiones-PED-143.md`».

**¿Los dos descuentos se suman?**
No se acumulan. Si un pedido cumple los dos, se aplica solo el mayor.

**«De más de 200 €»: ¿el pedido de exactamente 200,00 € cuenta?**
Sí, perdón por la redacción: es **a partir de 200,00 € inclusive**. Se mide sobre el subtotal, antes de descuentos.

**¿Sobre qué se calcula el IVA?**
IVA general del **21 %**, para todos los productos y clientes, sobre la **base imponible** (subtotal − descuento).

**¿Cómo se redondea?**
A 2 decimales, con **redondeo comercial (HALF_UP)**. Se redondea el descuento y se redondea el IVA. No se redondea línea a línea.

**¿Qué es el «total»?**
Base imponible + IVA.

**¿Qué pasa si falla el stock?**
Lo que dice PED-142: error y no cambia nada. El cálculo del precio no debe dejar nada a medias.

**¿Moneda?**
Euros. No hay más monedas.

**Importes totales cero**
Sentido común. Totales y subtotales ceros. No hay descuentos

**Premium**
Nuevo atributo del cliente, ya veremos de dónde obtenemos el origen de ese dato

**Recalculos**
Recalculamos siempre el total desde cero al confirmar, sin respetar ningún total previo
