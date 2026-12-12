# Glosario

Define los términos del dominio de Uristoky para que cualquier persona que lea la documentación o el código use las mismas palabras con el mismo significado. Los nombres de la última columna son los que se usan en el código y en la base de datos.

## Organización y usuarios

| Término | Definición | Regla | En el código |
|---|---|---|---|
| Organización | Empresa cliente que usa Uristoky. Es el límite de aislamiento de los datos. | RN-01 | `Organization` |
| Administrador global | Gestiona organizaciones, precios, límites y usuarios de la plataforma. No pertenece a ninguna organización ni ve su inventario. | RN-40, RN-41 | `GLOBAL_ADMIN` |
| Administrador de organización | Gestiona los usuarios y el inventario de su propia organización. | RN-05, RN-51 | `ORG_ADMIN` |
| Usuario | Rol que ejecuta las operaciones de inventario que se le autorizan. | RN-05 | `USER` |
| Solo lectura | Rol que consulta y exporta información, pero no modifica nada. | RN-07 | `READ_ONLY` |
| Rol | Conjunto de permisos asignado a una persona. Cada persona tiene exactamente uno. | RN-05 | `Role` |
| Cuenta de usuario | Registro de una persona con acceso a la plataforma (correo, rol, estado). No confundir con el rol "Usuario". | RN-49 | `AppUser` |
| Límite de usuarios | Máximo de usuarios activos de cualquier rol que puede tener una organización. | RN-48, RN-58 | `max_users` |
| Usuario activo / inactivo | El activo puede ingresar y ocupa un cupo del límite. El inactivo no ingresa y libera el cupo. Los usuarios no se eliminan. | RN-09 | `active` |
| Sesión | Periodo autenticado de un usuario. Se invalida al cerrar sesión o al desactivar la cuenta. | RN-09 | — |
| Activación de cuenta | Primer ingreso, donde el usuario define su contraseña y acepta la política de datos. | RN-10, RN-52 | `VerificationToken` |
| Doble factor (2FA) | Segundo paso de verificación al iniciar sesión. Obligatorio para el administrador global antes de producción. | RN-42 | — |

## Estado del servicio

| Término | Definición | Regla | En el código |
|---|---|---|---|
| Organización activa | Opera con normalidad. | RN-44 | `ACTIVE` |
| Organización suspendida | Sus usuarios quedan en solo lectura (consulta y exportación) sin cambiar sus roles. Se activa manualmente. | RN-44, RN-45 | `SUSPENDED` |
| Organización cerrada | No permite el acceso. Antes del cierre se concede el plazo pactado para exportar los datos. | RN-44, RN-39 | `CLOSED` |
| Periodo de prueba | Primer mes sin cobro, con fecha de fin registrada. En la fase MVP. | RN-43 | `trial_ends_at` |
| Precio mensual | Valor que paga cada organización. Los cambios no son retroactivos y se conserva su historial. | RN-46 | `monthly_price` |
| Precio fundador | 100.000 COP al mes, fijo durante 12 meses contados desde el fin de la prueba, para los primeros clientes. | RN-46 | — |
| Módulo | Función contratable por organización. En el MVP todos están incluidos en el precio. | RN-59 | `OrganizationModule` |
| Módulo base | Siempre activo en toda organización. Incluye autenticación, catálogo, almacenes, movimientos, búsqueda, importación y exportación. | RN-60 | — |
| Módulo opcional | Módulo que se activa o desactiva por organización. La desactivación aplica al final del periodo pagado, con 30 días de aviso. | RN-61, RN-67 | — |
| Auditoría | Registro inmutable de las acciones administrativas con usuario, fecha y organización. | RN-37, RN-42 | `AuditLog` |

## Catálogo

| Término | Definición | Regla | En el código |
|---|---|---|---|
| Producto | Artículo que se controla en el inventario. | RN-11 | `Product` |
| Código de producto | Identificador único dentro de la organización, sin distinguir mayúsculas. | RN-11 | `code` |
| Categoría | Agrupación de productos para clasificarlos. | RN-15 | `Category` |
| Unidad de medida | Forma de cuantificar un producto (unidad, kg, litro, metro). | RN-29 | `UnitOfMeasure` |
| Unidad base | Unidad en la que se guardan las cantidades de un producto. | RN-28 | — |
| Conversión / equivalencia | Relación entre unidades de la misma magnitud. | RN-27 | `UnitConversion` |
| Almacén | Espacio físico que contiene mercancía de la organización. | RN-16, RN-17 | `Warehouse` |
| Ubicación | Punto específico dentro de un almacén. Pertenece a uno solo. | RN-16 | `Location` |
| Ubicación "General" | Ubicación creada por defecto en cada almacén. No se puede eliminar. | RN-16 | `is_default` |

## Inventario

| Término | Definición | Regla | En el código |
|---|---|---|---|
| Existencias | Cantidad disponible de un producto en una ubicación. Es el término de uso general. | RN-53 | — |
| Saldo | Registro técnico donde se guardan las existencias por producto y ubicación. Debe coincidir con los movimientos. | RN-23 | `StockBalance` |
| Existencias totales | Suma de las existencias de un producto en todas sus ubicaciones. Se usa para alertas y desactivación. | RN-13, RN-30 | — |
| Movimiento | Registro inmutable de un cambio en las existencias. | RN-18 | `StockMovement` |
| Entrada | Movimiento que aumenta existencias. El costo es opcional. | RN-21, RN-55 | `ENTRY` |
| Salida | Movimiento que disminuye existencias. | RN-21 | `EXIT` |
| Transferencia | Traslado entre dos ubicaciones distintas. Genera dos movimientos enlazados. | RN-24 | `TRANSFER_OUT`, `TRANSFER_IN` |
| Ajuste de inventario | Corrección positiva o negativa por diferencia con el conteo físico. Solo el administrador de organización, con justificación. | RN-25 | `ADJUSTMENT` |
| Reversión | Movimiento nuevo que anula otro. Un movimiento solo se revierte una vez. | RN-26 | `REVERSAL` |
| Historial / kardex | Registro cronológico de todos los movimientos. | RN-18 | — |
| Stock negativo | Existencias por debajo de cero. No está permitido. | RN-19 | — |
| Transaccional | Operación que se completa entera o no se aplica nada. | RN-20 | — |
| Condición de carrera | Error que ocurre cuando dos operaciones simultáneas afectan la misma existencia. | RN-19 | — |

## Alertas y valoración

| Término | Definición | Regla | En el código |
|---|---|---|---|
| Nivel mínimo | Cantidad por debajo de la cual se necesita reponer. Es global por producto. | RN-30 | `min_stock` |
| Alerta de bajo inventario | Aviso cuando las existencias totales son iguales o inferiores al mínimo. Hay una sola activa por producto. | RN-31 | `LowStockAlert` |
| Costo unitario | Valor por unidad de un producto. Es opcional al registrar una entrada. | RN-55 | `unit_cost` |
| Costo promedio ponderado | Método de valoración que promedia el costo según las cantidades ingresadas. | RN-32 | `avg_cost` |
| Ajuste de costo | Registro justificado que fija el costo promedio de un producto sin editar movimientos anteriores. | RN-56 | `CostAdjustment` |
| Valor del inventario | Existencias multiplicadas por el costo promedio, por ubicación, producto y total. | RN-53 | — |
| Sin costo / valor incompleto | Marca para productos con existencias pero sin costo, y para el total que los incluye. | RN-57 | — |

## Importación, exportación y datos personales

| Término | Definición | Regla | En el código |
|---|---|---|---|
| Importación masiva | Carga de productos desde Excel o CSV. Es todo o nada: si hay errores no se importa nada. | RN-34, RN-35 | — |
| Exportación | Descarga de datos en Excel o CSV, disponible para todos los roles, incluso en organizaciones suspendidas. | RN-36 | — |
| Política de tratamiento de datos | Documento exigido por la Ley 1581 de 2012 que informa cómo se usan los datos personales. | RN-38 | `PolicyAcceptance` |
| Titular | Persona dueña de los datos personales, según la Ley 1581. | RNF-06 | — |