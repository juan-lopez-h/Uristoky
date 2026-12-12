
## Restriciones de forma explicita en el modelo plataforma y acceso
Restricciones: AppUser.organization_id solo puede ser NULL si el rol es administrador global (RN-40). AuditLog y OrganizationHistory son de solo inserción (RN-37, RN-46). OrganizationModule tiene clave compuesta, una fila por organización y módulo.
## Restriciones de forma explicita en el modelo catalogo

Restricciones: UNIQUE (organization_id, lower(code)) en Product (RN-11). min_stock >= 0 (RN-30). Cada Warehouse debe tener una Location con is_default = true que no se puede borrar (RN-16). from_unit_id y to_unit_id deben tener la misma magnitud (RN-27). organization_id en Location permite que la clave foránea compuesta garantice RN-04.

## Restricciones de forma explicita en el modelo inventario

Restricciones: el saldo nunca es negativo (RN-19). StockMovement no admite UPDATE ni DELETE, y esto se aplica con un trigger o permisos de base de datos (RN-18). UNIQUE (reverses_id) garantiza una sola reversión por movimiento (RN-26). Índice único parcial en LowStockAlert (product_id) WHERE status = 'ACTIVE' (RN-31). StockBalance se actualiza en la misma transacción que el movimiento (RN-20).
