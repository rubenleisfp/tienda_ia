# Reglas del equipo TiendaTech (para humanos y para la IA)

Este fichero resume cómo trabajamos en este proyecto. Si usas un agente, que lo lea antes de actuar.
Si usas un chat web, pégalo al principio de la conversación.

## Proyecto
- Aplicación Java de gestión de pedidos de una tienda online. Java 21, Maven, JUnit 5. Sin frameworks.
- Paquetes: `es.tiendatech.modelo`, `.repositorio`, `.servicio`, `.excepcion`.
- Código y mensajes en español. Mensajes de commit en español, en imperativo y con el código del ticket.

## Estilo de código (el del equipo, aunque Java permita más)
- Java clásico: **sin `record`, sin `var`, sin streams y sin lambdas.** Bucles `for`, getters y constructores.
  - Única excepción: la flecha `() -> ...` dentro de `assertThrows` en los tests.
- **Los importes son siempre `BigDecimal`, nunca `double` ni `float`.** Los redondeos se indican de forma explícita
  (`setScale(2, RoundingMode.HALF_UP)`).
- Los tests no usan librerías de mocks: usamos las implementaciones en memoria.
- Un test comprueba una cosa y su nombre dice qué (`sinStockSuficienteNoCambiaNada`).

## Cómo se trabaja
1. Primero se propone un **plan** y se espera aprobación. No se escribe código sin plan aprobado.
2. **Tests primero**: se escriben y se comprueba que fallan por el motivo correcto.
3. Cambios **pequeños y acotados**: solo los ficheros que pide la tarea. No se reformatea ni se «mejora» código que nadie ha pedido.
4. **No se modifican** `pom.xml`, ni se añaden dependencias, ni se tocan clases heredadas fuera de la tarea sin acordarlo.
5. El único comando que se ejecuta es `./mvnw test` (Windows: `mvnw.cmd test`). Nunca `git push`, ni instalar paquetes, ni borrar carpetas.
6. Si hay una duda de negocio, **se pregunta**; no se inventa una regla.
7. Al terminar, se resume qué se ha cambiado y qué no se ha podido comprobar. No se afirma que los tests pasan sin haberlos ejecutado.

## Datos
- Nada de datos personales reales, claves ni credenciales en el código, en los prompts ni en los ejemplos.
