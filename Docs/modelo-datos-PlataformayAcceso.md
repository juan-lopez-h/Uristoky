```mermaid
erDiagram
    ORGANIZATION ||--o{ AppUser: tiene 
    ORGANIZATION ||--o{ OrganizationModule: contrata
    ORGANIZATION ||--o{ AuditLog: "se audita en"
    AppUser ||--||  VerificationToken: recibe 
    VerificationToken
    PolicyAcceptance
    AuditLog
    OrganizationModule
     ORGANIZATION {
        uuid id PK
        string name
        string status "ACTIVE,SUSPEND,CLOSED"
        int max_users
        decimal monthly_price
        date trial_ends_at
        timeStamp created_at
    }
    AppUser {
        uuid id pk
        uuid Organization_id FK "NULL solo para admin global"
        uuid created_by FK "quien lo creo"
        String email UK "unico en toda a plataforma"
        String Password_hash
        String role "GLOBAL_ADMIN, ORG_ADMIN, USER, READ_ONLY"
        Boolean active 
        timestamp created_ad 
    }
    OrganizationModule{
        uuid Organization_id PK,FK
        String module_code PK
        Boolean Active
        timestamp activated_at 
        timestamp deactivated_at
    }



```