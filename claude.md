# Uristoky

SaaS multi-organización de control de inventario (multi-almacén, multi-ubicación). Cada organización cliente gestiona sus productos, almacenes y movimientos de forma aislada. MVP para 3 clientes.

## Stack
- Java 25, Spring Boot (verificar versión en build.gradle), Gradle
- PostgreSQL, migraciones con Flyway
- Spring Security, Spring Data JPA, springdoc-openapi
- Paquete raíz: `com.uristok`

## Comandos
- Compilar y probar: `./gradlew build`
- Solo pruebas: `./gradlew test`
- Ejecutar local: `./gradlew bootRun`
- Antes de dar una tarea por terminada, `./gradlew build` debe pasar.

## Documentación (fuente de verdad)
Lee estos archivos antes de implementar cualquier historia:
- `Docs/backlog.md`: épicas e historias de usuario (HU) con criterios de aceptación [backlog](Docs/backlog.md)
- `Docs/Requisitos/RFyRNF.md`: requisitos funcionales y no funcionales [requisitos](Docs/Requisitos/RFyRNF.md)
- `Docs/ReglasDelNegocio.md`: reglas RN-01 a RN-67 [reglas_negocio](Docs/ReglasDelNegocio.md)
- `Docs/disenio/modelo-datos.md`: ERD y restricciones [modeloDatos](Docs/disenio/modeloDatos.md)
- `Docs/disenio/glosario.md`: términos y nombres en inglés para el código [glosario](Docs/disenio/glosarioDatos.md)
- `Docs/disenio/decisiones.md`: decisiones de diseño [decisiones](Docs/disenio/decisiones.md)

Si algo contradice a esos documentos, avisa y no improvises. No cambies una regla de negocio por tu cuenta.

## Idioma
- Código, tablas, columnas, clases y endpoints en **inglés**, según el glosario (Organization, Warehouse, Location, StockBalance, StockMovement...).
- Documentación y mensajes de error al usuario en **español**.

## Reglas críticas (nunca romperlas)
1. **Aislamiento (RN-01 a RN-04):** todo registro de negocio lleva `organization_id`. La organización sale SIEMPRE de la sesión en el servidor, nunca de un parámetro del cliente. Toda consulta filtra por ella. Las claves foráneas compuestas impiden relacionar registros de organizaciones distintas.
2. **Permisos en el backend (RN-06):** la interfaz solo oculta opciones. Cada endpoint valida rol y organización.
3. **Administrador global (RN-40, RN-41):** no pertenece a ninguna organización y NO accede a datos de inventario.
4. **Movimientos inmutables (RN-18):** `StockMovement` nunca se actualiza ni se borra. Se corrige con ajuste o reversión (una sola vez por movimiento, RN-26).
5. **Existencias nunca negativas (RN-19)** por producto y ubicación, validado en backend y protegido contra concurrencia (bloqueo de fila o equivalente).
6. **Transacciones (RN-20):** el movimiento y la actualización del saldo van en una sola transacción. Una transferencia genera dos movimientos enlazados por `transfer_id` en la misma transacción.
7. **Saldo = suma de movimientos (RN-23).** Solo un servicio modifica `StockBalance`; ningún otro código lo toca.
8. **Fecha y usuario del movimiento los asigna el servidor (RN-22).**
9. **Nada se elimina:** usuarios, productos, almacenes y categorías se desactivan (RN-09, RN-13, RN-17).
10. **Cantidades y dinero con `BigDecimal`** (`NUMERIC` en BD), nunca `float` ni `double` (RN-28).
11. **Todo o nada en importaciones (RN-34).**
12. **Organización suspendida = solo lectura, con exportación (RN-44, RN-36).**

## Convenciones
- Roles: enum `Role { GLOBAL_ADMIN, ORG_ADMIN, USER, READ_ONLY }`. Usar `@Enumerated(EnumType.STRING)`, nunca `ORDINAL`. Misma regla para estados y tipos, con `CHECK` en la base de datos.
- Migraciones Flyway: `V<n>__descripcion.sql`. **Nunca editar una migración ya aplicada**; crear una nueva.
- Las restricciones que el ERD no dibuja (CHECK, índices únicos parciales, bloqueo de movimientos) van en SQL.
- Capas: controller → service → repository. La lógica de negocio vive en los services. Los controllers no acceden a repositorios.
- DTOs separados de las entidades; los DTOs viven dentro del paquete `com.uristok`.
- Errores con mensajes claros en español. El login nunca revela si falló el correo o la contraseña (RN-10).
- Commits pequeños, uno por historia o tarea, con el código de la HU en el mensaje (ej. `HU-13: registrar entradas`).

## Seguridad
- Nunca subir secretos. Configuración por variables de entorno; `.env` en `.gitignore`; mantener `.env.example` con valores falsos.
- Contraseñas solo con hash (bcrypt o argon2). Tokens de activación y restablecimiento: guardar solo su hash, de un solo uso y con vencimiento.
- Sin credenciales por defecto en el código. El administrador global se crea con un script que pide la contraseña.
- Solo datos de ejemplo inventados en seeds y pruebas.
- El repositorio será visible públicamente: no incluir precios pactados, nombres de clientes ni datos reales.

## Pruebas
- Toda historia incluye pruebas. Las reglas críticas (1 a 8) tienen pruebas automáticas que citan el número de la regla.
- Siempre probar: aislamiento entre organizaciones, permisos por rol y concurrencia en salidas y transferencias.
- Usar PostgreSQL real en las pruebas de integración (Testcontainers), no una base en memoria.

## Cómo trabajar una historia
1. Leer la HU, sus RN y las tablas involucradas.
2. Proponer un plan breve antes de escribir código.
3. Migración (si aplica), entidades, servicio, controller, pruebas.
4. Ejecutar `./gradlew build`.
5. Resumir qué cambió y qué reglas quedaron cubiertas.
Una historia por sesión. No avanzar a la siguiente sin que pase `build`.

## Fuera del alcance del MVP
Módulos de pago (RF-41, RF-42), proveedores, compras, ventas, facturación electrónica, pasarela de pagos y suspensión automática. La tabla `organization_module` existe desde el inicio con todos los módulos del MVP activos por defecto.