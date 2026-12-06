```mermaid
erDiagram
    ORGANIZATION ||--o{ AppUser: tiene 
    AppUser ||--||  VerificationToken: tiene 
    VerificationToken
    PolicyAcceptance
    AuditLog
    OrganizationHistory
    OrganizationModule
     ORGANIZATION {
        uuid id PK
        string name
        string status
        int max_users
        decimal monthly_price
        date trial_ends_at
    }
    AppUser {
        uuid id pk
        uuid Organization_id FK
        String email UK
        String role 
        Boolean active 
    }
    
```