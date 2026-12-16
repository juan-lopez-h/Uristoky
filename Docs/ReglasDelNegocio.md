# **Reglas del negocio**

Reglas necesarias para el negocio


## 1. Organización y aislamiento
RN-01: Todo registro de negocio pertenece a una sola organización y ese vínculo no cambia. La única excepción es el administrador global, que no pertenece a ninguna (RN-40).

RN-02: La organización de una operación sale de la sesión en el servidor. El administrador global gestiona organizaciones indicando la organización destino de forma explícita, y cada acción queda en auditoría.

RN-03: Ningún usuario puede leer, crear, modificar ni exportar datos de otra organización. Esto incluye búsquedas, reportes, importaciones y exportaciones.

RN-04: Un registro solo puede relacionarse con registros de su misma organización (un movimiento no puede apuntar a un producto o almacén de otra).
## 2. Usuarios y roles

RN-05: Hay cuatro roles fijos: administrador global, administrador de organización, usuario y solo lectura. Cada persona tiene exactamente uno.

RN-06: Los permisos se validan siempre en el backend. La interfaz solo oculta opciones por comodidad.

RN-07: El rol solo lectura nunca puede crear, modificar ni eliminar nada.

RN-08: Toda organización activa tiene al menos un administrador de organización activo. No se puede desactivar ni degradar al último.

RN-09: Los usuarios no se eliminan, solo se desactivan. Un usuario desactivado no puede iniciar sesión y sus sesiones activas se invalidan.

RN-10: Las contraseñas se guardan solo con hash seguro (bcrypt o argon2) y nunca aparecen en registros ni respuestas. El error de login es genérico y no revela si falló el correo o la contraseña. Nadie conoce la contraseña de otro: al crear un usuario se le envía un enlace de activación o una contraseña temporal de primer uso.

## 3. Productos y categorías

RN-11: El código de producto es único dentro de la organización, sin distinguir mayúsculas ni espacios sobrantes.

RN-12: Un producto con movimientos no puede cambiar de código ni de unidad de medida.

RN-13: Los productos no se eliminan, solo se desactivan, y únicamente si sus existencias totales son 0. “Existencias totales” significa la suma de todas las ubicaciones.

RN-14: Un producto inactivo no admite nuevos movimientos, pero conserva su historial y sigue apareciendo en consultas históricas.

RN-15: Una categoría desactivada no se puede asignar a productos nuevos, pero los productos que ya la tienen la conservan.

## 4. Almacenes y ubicaciones

RN-16: Una ubicación pertenece a un único almacén. El nombre es único por organización (almacenes) y por almacén (ubicaciones). Todo almacén nace con una ubicación "General" que no se puede eliminar. Las demás ubicaciones son opcionales.

RN-17: Un almacén o ubicación solo se puede desactivar si su saldo es 0 (en el caso de un almacén, en todas sus ubicaciones). Desactivar un almacén desactiva también sus ubicaciones. Uno inactivo no recibe movimientos, pero conserva su historial.

## 5. Movimientos de inventario (el corazón)

RN-18: Los movimientos son inmutables: no se editan ni se borran. Se corrigen con un movimiento nuevo de ajuste o reversión.

RN-19: Las existencias no pueden quedar negativas por producto y ubicación. La validación es en el backend y protegida contra operaciones simultáneas.

RN-20: Cada operación que cambia existencias (el movimiento y la actualización del saldo) ocurre en una sola transacción: se completa entera o no se aplica nada.

RN-21: La cantidad de entradas, salidas y transferencias siempre es mayor que 0. El tipo de movimiento define si suma o resta.

RN-22: La fecha y el usuario de cada movimiento los asigna el servidor, no el cliente.

RN-23: El saldo de cada producto en cada ubicación coincide con la suma de sus movimientos. Los totales por almacén y por organización se obtienen sumando ubicaciones.

RN-24: En una transferencia, origen y destino deben ser ubicaciones distintas. Pueden ser del mismo almacén o de almacenes diferentes.

RN-25: Los ajustes solo los hace un administrador de organizacion, con justificación obligatoria y cantidad distinta de 0.

RN-26: Un movimiento solo se puede revertir una vez. La reversión referencia al original y no se permite si dejaría existencias negativas.

## 6. Unidades de medida

RN-27: Solo se convierten unidades de la misma magnitud (masa con masa, volumen con volumen, etc.).

RN-28: Las cantidades se guardan en la unidad base del producto, con tipo numérico decimal exacto. Nunca se usan decimales de punto flotante.

RN-29: Las unidades “enteras” (como unidades) no aceptan decimales. Las demás tienen un máximo de decimales definido.

## 7. Alertas

RN-30: El mínimo es global por producto, debe ser 0 o mayor y se compara contra las existencias totales (suma de ubicaciones). Sin mínimo configurado, no hay alerta.

RN-31: Hay alerta cuando las existencias totales son iguales o inferiores al mínimo. Existe una sola alerta activa por producto, y se cierra sola cuando se supera el mínimo.

## 8. Valoración

RN-32: El costo promedio ponderado es por producto y a nivel de organización. Solo las entradas con costo lo modifican.

RN-33: Un movimiento ya registrado conserva su costo y no se recalcula con cambios posteriores.

## 9. Importación y exportación

RN-34: Toda importación se valida primero. Si hay errores no se importa nada: se informa cada error con su fila y el usuario corrige y reintenta.

RN-35: Una importación nunca sobrescribe productos existentes. Los códigos duplicados se rechazan.

RN-36: La exportación está disponible para todos los roles, incluido solo lectura y las organizaciones suspendidas.

## 10. Auditoría y datos personales

RN-37: Se registran las acciones administrativas (crear o desactivar usuarios, cambios de rol, ajustes, importaciones) con usuario, fecha y organización.

RN-38: Al registrar usuarios se deja constancia de la aceptación de la política de datos (Ley 1581).

RN-39: Al terminar el contrato, el cliente puede exportar sus datos y estos se eliminan en el plazo pactado.

## 11. Administrador global y gestión de la plataforma

RN-40: El administrador global no pertenece a ninguna organización.

RN-41: El administrador global no ve datos de inventario.

RN-42: Se registran en auditoría las acciones del administrador global y se requiere 2FA antes de producción.

RN-43: Cada organización tiene estado, límite de usuarios, precio mensual, fecha de fin de prueba y módulos contratados.

RN-44: Una organización suspendida deja a sus usuarios en solo lectura, con consulta y exportación, y esto prevalece sobre sus módulos contratados. Una organización cerrada no permite acceso. Antes del cierre se concede el plazo pactado para exportar los datos (RN-39).

RN-45: El cambio de estado de una organización es manual; el sistema solo muestra alertas.

RN-46: El precio se define por organización, sin efecto retroactivo, y se conserva el historial de cambios.

## 12. Gestión de usuarios y acceso

RN-47: No hay autorregistro; la creación de usuarios la realiza un administrador (global o de organización).

RN-48: Cada organización tiene un límite de usuarios activos que no se puede superar.

RN-49: El correo electrónico de un usuario es único en toda la plataforma.

RN-50: El alcance de quién puede desactivar a quién depende del rol (El administrador global puede desactivar a cualquier usuario. El administrador de organización solo a los usuarios que él creó o pertenezcan a su organizacion/enpresa. Nadie puede desactivarse a sí mismo).

RN-51: El administrador de organización solo puede crear usuarios con rol de usuario o solo lectura, no otros administradores de organización.

RN-52: El usuario debe aceptar la política de tratamiento de datos en su primer ingreso a la plataforma.

## 13. Existencias por ubicación y costo

RN-53: Existencias y valor se llevan por producto y ubicación. El total de la organización es la suma de sus ubicaciones, sin duplicar valores.

RN-54: Una entrada sin ubicación explícita va a "General" del almacén elegido. Las salidas y transferencias siempre exigen ubicación de origen.

RN-55: El costo unitario es opcional en las entradas. Una entrada sin costo no altera el costo promedio.

RN-56: El costo se puede completar o corregir con un ajuste de costo: un registro nuevo, solo para administradores de organización, con justificación, que fija el costo promedio desde ese momento sin editar movimientos anteriores.

RN-57: Los productos con existencias pero sin costo se muestran como "sin costo", y el valor total se marca como incompleto mientras exista alguno.

RN-58: El límite de usuarios de una organización no puede fijarse por debajo de sus usuarios activos actuales.

## 14. Módulos (aplica cuando existan módulos de pago)
RN-59: Existe un catálogo de módulos definido por la plataforma. Los clientes no crean ni modifican módulos.

RN-60: El módulo base está siempre activo en toda organización activa y no se puede desactivar. Incluye autenticación y usuarios, productos y categorías, almacenes y ubicaciones, movimientos e historial, búsqueda y filtros, y la importación y exportación de información.

RN-61: Solo el administrador global activa o desactiva módulos. El administrador de organización solo consulta cuáles tiene contratados.

RN-62: Un módulo solo se activa si sus dependencias están activas, y no se desactiva si otro módulo activo depende de él.

RN-63: Un módulo inactivo se bloquea en el backend (error "módulo no contratado") y se oculta en la interfaz.

RN-64: Desactivar un módulo nunca elimina datos. Se conservan, se pueden consultar y exportar, pero no crear ni modificar. Al reactivarlo, todo vuelve a estar disponible.

RN-65: Desactivar un módulo no afecta el módulo base.

RN-66: Cada activación o desactivación se registra con módulo, organización, fecha, usuario y precio vigente, y queda en la auditoría.

RN-67: El precio de una organización es el precio base más el de los módulos de pago que tenga activos. Los módulos incluidos en el MVP no tienen cargo adicional. Una activación aplica de inmediato. Una desactivación aplica al final del periodo pagado y debe acordarse con 30 días de anticipación.