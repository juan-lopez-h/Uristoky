```mermaid
erDiagram
    
    
    ORGANIZATION ||--o{ Category: "tiene"  
    ORGANIZATION ||--o{ Product: tiene 
    ORGANIZATION ||--o{ Warehouse: tiene 
     
    Category ||--o{ Product: clasifica
    UnitOfMeasure ||--o{ Product: mide 
    UnitOfMeasure ||--o{ UnitConversion: "unidad origen" 
    UnitOfMeasure ||--o{ UnitConversion: "unidad destino "
    Warehouse ||--o{ Location: contiene  
    
    Product {
        uuid id PK
        uuid organization_id FK
        uuid category_id FK
        uuid unit_id FK
        String code "unico por organizacion, sin distinguir mayusculas"
        String name 
        String description 
        decimal min_stock "NULL= sin alerta"
        decimal avg_stock "NULL= sin costo"
        boolean active
        timestamp created_at
    } 
    Category {
        uuid id PK
        uuid organization_id FK
        String name "unico por organizacion/empresa"
        boolean active 
    }
    UnitOfMeasure {
        uuid id PK
        String code UK
        String magnitude "MASS, VOLUME, LENGTH, COUNT"
        boolean allows_decimals
        int max_decimals
    }
    UnitConversion {
        uuid id PK
        uuid from_unit_id FK
        uuid to_unit_id FK
        decimal factor "mismas magnitudes"
    }
    Warehouse {
        uuid id PK
        uuid organization_id FK
        String name "unico por organizacion"
        boolean active
    }
    Location {
        uuid id PK
        uuid warehouse_id FK
        uuid organization_id FK
        String name "unico por almacen"
        boolean is_default "la ubicacion" 
        boolean active
    }

```