# Decisiones tomadas para poder definir un mvp inicial

## Valoración del inventario:
promedio ponderado (lo más simple y habitual) o PEPS. Recomiendo promedio ponderado para el MVP.

## Unicidad del código de producto:
único por organización.
## Stock negativo:
no se puede, en esta version del mvp no hay stock negativo
## Multi-organización: 
una sola base de datos con organization_id en cada tabla.
## Stock: 
tabla de saldos actualizada de forma transaccional, más tabla de movimientos de solo inserción.
## Condiciones para no desactivar un producto:
 debe tener existencias mayores a 0.

##sesiones en servidor
al ser necesario invalidar sesiones, entre jwt y sesiones se toma la decision de implementar esta ultima 
