```mermaid
erDiagram
    AppUser ||--o{ AppUser: crea
    ORGANIZATION ||--o{ AppUser: tiene 
    AppUser ||--||  VerificationToken: recibe
    ORGANIZATION ||--o{ OrganizationModule: contrata
    ORGANIZATION ||--o{ AuditLog: "se audita en"
    AppUser ||--o{ AuditLog: realiza
    
    AppUser ||--o{ PolicyAcceptance: acepta
    ORGANIZATION ||--o{ OrganizationHistory: "registra cambios"
    OrganizationModule
     ORGANIZATION {
        uuid id PK
        string name
        string status "ACTIVE,SUSPENDED,CLOSED"
        int max_users
        decimal monthly_price
        date trial_ends_at
        timeStamp created_at
    }
    AppUser {
        uuid id PK
        uuid Organization_id FK "NULL solo para admin global"
        uuid created_by FK "quien lo creo"
        String email UK "unico en toda a plataforma"
        String Password_hash
        String role "GLOBAL_ADMIN, ORG_ADMIN, USER, READ_ONLY"
        Boolean active 
        timestamp created_at
    }
    OrganizationModule{
        uuid Organization_id PK,FK
        String module_code PK
        Boolean Active
        timestamp activated_at 
        timestamp deactivated_at
    }
    OrganizationHistory{
        uuid id PK
        uuid changed_by
        uuid organization_id FK
        String field  "max_users, Monthly_price, status"
        String old_value
        String new_value
        date effective_from
        timestamp created_at
    }
    VerificationToken{
        uuid id PK
        uuid user_Id FK
        String type "ACTIVATION, PASSWORD_RESET"
        String token_hash "nunca en claro"
        timestamp expire_at
        timestamp used_at
    }
    PolicyAcceptance{
        uuid id PK
        uuid user_id FK
        string policy_version
        timestamp accepted_a
    }
    AuditLog{
    uuid id PK
    uuid organization_id FK "NULL en acciones de plataforma"
    uuid user_id FK
    string action
    string entity_type
    uuid entity_id
    json details
    timestamp created_a
    }


```