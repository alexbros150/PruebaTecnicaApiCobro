## Colección de Postman

Se incluye una colección de Postman para facilitar las pruebas de la API.

Ubicación:
postman/Prueba BancoCuscatlan.postman_collection.json

1 Abrir Postman
2 Click en "Import"
3 Seleccionar el archivo .json
4 Agregar header en cada request:
5 Authorization: Bearer lagirontokenTest

# API de Cobros Automáticos

## Descripción

Servicio REST desarrollado con Spring Boot para gestionar clientes, registrar cobros automáticos simulados, procesarlos de forma individual o por lotes y mantener trazabilidad mediante auditoría. Se realizó de esta forma porque en la entrevista comenté que mi punto fuerte era C# pero con esto quiero mostrar que puedo utilizar lenguaje Java, también tuve un curso sobre Spring Boot en Intecap.

## Tecnologías utilizadas

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL
- Bean Validation
- Lombok
- JUnit 5
- Mockito
- Maven

## Requisitos previos

- Java 21
- MySQL 8.0
- MySQL Workbench
- Maven Wrapper incluido en el proyecto

## Configuración de base de datos

Crear la base de datos:

```sql
CREATE DATABASE cobros_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```
## Ejecutar la aplicación con el comando:

.\mvnw clean spring-boot:run

## La API se ejecuta en:
http://localhost:8080

## Ejecutar pruebas unitarias
.\mvnw test

## Seguridad

Todos los endpoints requieren el header:

Authorization: Bearer lagirontokenTest

## Decisiones técnicas y trade-offs
# IDE Utilizado 
Se utilizó Visual Studio Code por su ligereza y soporte multilenguaje.
Como trade-off, se pierde integración avanzada con Spring comparado con IntelliJ IDEA, pero se compensa con extensiones como Spring Boot Extension Pack y REST Client.

## Spring Boot

Se utilizó Spring Boot por su rapidez para construir APIs REST, integración con JPA, validaciones y facilidad de configuración.

## Base de datos relacional

Se utilizó MySQL porque las entidades tienen relaciones claras entre cliente, cobro y auditoría. Esto permite consistencia transaccional.

## JPA/Hibernate

Se utilizó para poder ejecutar de forma más rapida las peticiones a base de datos

ddl-auto=update

Se utilizó para simplificar la creación automática de tablas durante la prueba técnica.

## Idempotencia

El procesamiento de cobros verifica el estado actual. Si un cobro ya está PROCESADO o FALLIDO, no se reprocesa.

## Seguridad

Se implementó seguridad básica mediante token estático en header. En producción se recomienda JWT u OAuth2.

## Auditoría

Se registra auditoría en los eventos de procesamiento individual y por lote para mantener trazabilidad.

## Logs

Se implementó un filtro HTTP para registrar método, ruta, código de respuesta y tiempo de ejecución por request.