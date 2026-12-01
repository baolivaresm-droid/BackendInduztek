# BackendInduztek

API REST en Spring Boot para la aplicacion movil de terreno de **Induztek Ingenieria SpA**.

## Stack

- Java 21
- Spring Boot 4.2.0
- Maven
- Spring Web MVC
- Spring Data JPA
- Bean Validation
- MySQL 8
- H2 para pruebas

## Configuracion

La base de datos se crea automaticamente al arrancar:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/induztek_db?createDatabaseIfNotExist=true
```

Variables opcionales:

```bash
DB_USER=root
DB_PASSWORD=tu_clave
```

## Ejecutar

```bash
./mvnw spring-boot:run
```

En Windows:

```bash
mvnw.cmd spring-boot:run
```

El backend queda disponible en `http://localhost:8080`. Los IDs son `Long`. `pdfPath` y `fotoPath` son locales de Android y **no** forman parte del contrato de `Medicion` ni `Informe`.

`CondicionesAmbientales` se modela como objeto embebido (`@Embedded`) en `Medicion` e `Informe`, con `temperatura`, `humedad`, `puntoRocio`, `presionSuperficial`, `presionNivelMar`, `viento`, `altitud`, `codigoClima`, `fechaConsulta` y `fuente`.

## Endpoints principales

```text
POST   /api/auth/login
GET    /api/usuarios
POST   /api/usuarios
PUT    /api/usuarios/{id}
DELETE /api/usuarios/{id}
PATCH  /api/usuarios/{id}/estado

GET    /api/empresas
POST   /api/empresas
PUT    /api/empresas/{id}
DELETE /api/empresas/{id}

GET    /api/sucursales
POST   /api/sucursales
PUT    /api/sucursales/{id}
DELETE /api/sucursales/{id}

GET    /api/maquinas
POST   /api/maquinas
PUT    /api/maquinas/{id}
DELETE /api/maquinas/{id}

GET    /api/mediciones
POST   /api/mediciones
PUT    /api/mediciones/{id}
DELETE /api/mediciones/{id}

GET    /api/informes
POST   /api/informes
PUT    /api/informes/{id}
DELETE /api/informes/{id}

GET    /api/asignaciones
POST   /api/asignaciones
DELETE /api/asignaciones/{usuarioId}/{sucursalId}
```

## Credenciales demo

| Rol | Correo | Contrasena |
|---|---|---|
| Administrador | `admin@induztek.cl` | `Induztek2026!` |
| Tecnico | `tecnico@induztek.cl` | `Induztek123!` |

## Pruebas

```bash
./mvnw test
```

En Windows:

```bash
mvnw.cmd test
```

Las pruebas usan H2 en memoria y no requieren MySQL. JaCoCo genera `target/site/jacoco/index.html`; la meta académica es **80%**, a verificar con el reporte.

Arranque con H2 sin MySQL:

```bash
mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=test -Dspring-boot.run.testClasspath=all
```
