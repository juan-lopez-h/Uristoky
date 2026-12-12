```mermaid
    erDiagram
    Product ||--o{ StockBalance : "tiene saldo"
    Location ||--o{ StockBalance : almacena
    Product ||--o{ StockMovement : registra
    Location ||--o{ StockMovement : afecta
    AppUser ||--o{ StockMovement : realiza
    StockMovement |o--o| StockMovement : "revierte a"
    Product ||--o{ CostAdjustment : "ajusta costo"
    AppUser ||--o{ CostAdjustment : registra
    Product ||--o{ LowStockAlert : genera

    StockBalance {
        uuid product_id PK, FK
        uuid location_id PK, FK
        uuid organization_id FK
        decimal quantity "CHECK quantity >= 0"
        timestamp updated_at
    }
    StockMovement {
        uuid id PK
        uuid organization_id FK
        uuid product_id FK
        uuid location_id FK
        uuid user_id FK "lo asigna el servidor"
        string type "ENTRY, EXIT, TRANSFER_OUT, TRANSFER_IN, ADJUSTMENT, REVERSAL"
        decimal quantity "CHECK quantity > 0"
        decimal unit_cost "opcional"
        uuid transfer_id "une las dos patas de una transferencia"
        uuid reverses_id FK "UNIQUE: se revierte una sola vez"
        string justification "obligatoria en ajuste y reversion"
        timestamp created_at "lo asigna el servidor"
    }
    CostAdjustment {
        uuid id PK
        uuid organization_id FK
        uuid product_id FK
        uuid user_id FK
        decimal previous_avg_cost
        decimal new_avg_cost
        string justification "obligatoria"
        timestamp created_at
    }
    LowStockAlert {
        uuid id PK
        uuid organization_id FK
        uuid product_id FK
        string status "ACTIVE, CLOSED"
        decimal quantity_at_open
        timestamp opened_at
        timestamp closed_at
    }
```
