# Cobranza Vecinal v2.2.0

Sistema de escritorio y API REST para la gestión administrativa, financiera y operativa de condominios, desarrollado en Java 17 con Spring Boot 3, Spring Data JPA y Java Swing.

## Requisitos
- JDK 17 o superior
- Maven Wrapper incluido (`mvnw.cmd` / `./mvnw`)
- PostgreSQL 18 (perfil `external`) o H2 embebida (perfil `dev`, respaldo automático)

## Base de Datos
- **PostgreSQL (`external`)**: `jdbc:postgresql://localhost:5432/cobranza_vecinal_db` (esquemas `seguridad`, `personas`, `inmuebles`, `operaciones`, `financiero`). Al iniciar, la aplicación detecta PostgreSQL automáticamente; si no responde, inicia con H2 local (`./data/cobranzadb`).
- Scripts DDL y datos iniciales en `src/main/resources/`:
  - `schema-external-postgresql.sql`
  - `data-external.sql`
  - `schema-external-mysql.sql`

## Ejecución
```bash
# Compilar y ejecutar pruebas unitarias e integración
.\mvnw.cmd clean test

# Ejecutar aplicación de escritorio
.\mvnw.cmd spring-boot:run
```

## Credenciales Iniciales
- Administrador: `admin` / `admin123`
- Conserje: `conserje` / `conserje123`
- Residente: `residente` / `residente123`
