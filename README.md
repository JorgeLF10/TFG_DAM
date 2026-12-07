TrueFit - Backend
Servidor de TrueFit, una aplicación móvil que resuelve mitos y dudas sobre nutrición, entrenamiento y suplementación apoyándose en estudios científicos. Proyecto de fin de ciclo (DAM).
API REST con Java 17 y Spring Boot.
Autenticación con JWT y roles (usuario y administrador).
Base de datos PostgreSQL.
Despliegue con Docker en Render.
La aplicación móvil que usa esta API está en otro repositorio: https://github.com/JorgeLF10/App_TFG .
Estructura
```
src/main/java/com/tfg/truefit/backend/
  dao/        Acceso a datos (repositorios JPA y entidades)
  BO/         Lógica de negocio (interfaces y BOImpl)
  DTO/        Objetos de transferencia
  mapper/     Conversión entre entidades y DTO
  rest/       Interfaces de la API y restImpl/ (controladores)
  security/   Configuración de seguridad y JWT
  exception/  Errores de la API
  client/     Cliente de la API de Crossref
```
Requisitos
Java 17
PostgreSQL 14 o superior
Puesta en marcha
Crear la base de datos:
```sql
   CREATE DATABASE "TrueFit";
   ```
Revisar `src/main/resources/application.properties` y poner tu usuario y contraseña de PostgreSQL, un secreto para el JWT y los datos del administrador inicial. El servidor arranca en el puerto `8089`.
Arrancar:
```bash
   ./mvnw spring-boot:run
   ```
Las tablas se crean automáticamente al arrancar. Los mitos, ejercicios y estudios se cargan con los endpoints de administración.
Pruebas
```bash
./mvnw test
```
Producción

En Render el servidor usa el perfil `prod`, que lee estas variables de entorno:

Variable	Descripción

`DB_URL`	URL JDBC de la base de datos

`DB_USER`	Usuario de la base de datos

`DB_PASSWORD`	Contraseña de la base de datos

`JWT_SECRET`	Secreto con el que se firman los tokens

`ADMIN_EMAIL`	Email del administrador inicial

`ADMIN_PASSWORD`	Contraseña del administrador inicial

`PORT`	Puerto (lo asigna Render)

El `Dockerfile` construye la imagen con Maven y ejecuta el `.jar` con Java 17.

API

Método	Ruta	Acceso

POST	`/api/auth/registro`, `/api/auth/login`	Público

GET	`/api/auth/yo`	Usuario (con token)

GET	`/api/mitos`, `/api/mitos/{id}`, `/api/categorias`	Público

GET	`/api/ejercicios`, `/api/ejercicios/{id}`, `/api/estudios`, `/api/estudios/{id}`	Público

GET, PUT, DELETE	`/api/guardados`, `/api/guardados/{mitoId}`	Usuario (con token)

POST, PUT, DELETE	`/api/admin/mitos`, `/api/admin/ejercicios`	Administrador

POST	`/api/admin/estudios/importar`	Administrador

La búsqueda de mitos acepta los parámetros `search` y `category`. El administrador importa estudios a partir de su DOI, consultando la API pública de Crossref.

Autor

Jorge León Flores - Proyecto Intermodular, Desarrollo de Aplicaciones Multiplataforma.
