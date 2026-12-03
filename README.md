# Secret Recipes API

Secret Recipes API sirve como recetario personal, permite a cada usuario guardar, organizar y gestionar sus propias recetas de cocina de forma segura sin que otros usuarios puedan verlas ni modificarlas.

## Características principales

- **Autenticación y seguridad (JWT):** Registro e inicio de sesión de usuarios mediante tokens JWT, stateless y con contraseñas cifradas.
- **Privacidad y aislamiento por usuario:** Cada receta queda vinculada de forma estricta a su creador (`@AuthenticationPrincipal`). Los usuarios no pueden consultar, modificar ni eliminar recetas que no le pertenecen.
- **Gestión CRUD completa:** Crear recetas  (`POST`), consultar individualmente o el listado completo de las recetas propias del usuario  (`GET`), actualizar las recetas  (`PATCH`) y eliminarlas (`DELETE`).
- **Validación y manejo centralizado de errores:** Validación de datos de entrada con Jakarta Validation e intercepción global de excepciones mediante `GlobalExceptionHandler` para devolver respuestas HTTP estandarizadas.
- **Despliegue contenerizado:** Entorno listo para levantar la aplicación Spring Boot junto con PostgreSQL 16 mediante Docker y Docker Compose.
  
## Tecnologías utilizadas

* **Lenguaje:** Java 25
* **Framework:** Spring Boot 4.0.8
* **Seguridad:** Spring Security + JWT
* **Base de datos:** PostgreSQL 
* **Herramientas:** Maven, Lombok, MapStruct, Docker, Docker compose, JUnit 5, Mockito, Jakarta Validation, JWT

## Requisitos previos

* Docker instalado y en ejecución.

## Instalación y ejecución en local

**Clonar el repositorio:**
   ```
  git clone [https://github.com/patricia-olmaj/secret-recipes-api.git](https://github.com/patricia-olmaj/secret-recipes-api.git)
cd secret-recipes-api
   ```
## Configurar las variables de entorno
Crea un archivo .env en la raíz del proyecto junto al docker-compose.yaml con las siguientes variables:
```
    DB_PORT=
    DB_NAME=
    DB_USERNAME=
    DB_PASSWORD=
    JWT_SECRET_KEY=
    JWT_EXPIRATION=
```

## Arrancar Dockerfile
    ```
    docker compose up --build -d
    ```
    
## Revisar logs de springboot 
    ```
    docker compose logs -f app
    ```

## Detener los servicios 

   ```
   docker compose down
   ```

## Borrar los datos almacenados en la base de datos

   ```
   docker compose down -v
   ```

## Endpoints principales

Todas las rutas tienen como prefijo `/api/v1`

Filtro de seguridad: Cada vez que el usuario quiera hacer algo con sus recetas, tendrá que presentar el token JWT en la cabecera `Authorization: Bearer <token>`.

## Autenticación (`/api/v1/auth`)

| Método | Ruta | Descripción | Autenticación | Código éxito |
| :--- | :--- | :--- | :---: | :---: |
| `POST` | `/api/v1/auth/register` | Registra un nuevo usuario y devuelve su token JWT | No | `200 OK` |
| `POST` | `/api/v1/auth/login` | Autentica al usuario y devuelve su token JWT | No | `200 OK` |

## Recetas (`/api/v1`)

Cada receta pertenece a cada usuario y puede gestionar sus recetas.


| Método | Ruta | Descripción | Autenticación | Código éxito |
| :--- | :--- | :--- | :---: | :---: |
| `GET` | `/api/v1/me/recipes` | Obtiene todas las recetas del usuario autenticado | Sí (Bearer) | `200 OK` |
| `GET` | `/api/v1/me/recipes/{id}` | Obtiene el detalle de una receta propia por su ID | Sí (Bearer) | `200 OK` |
| `POST` | `/api/v1/recipes` | Crea una nueva receta asociada al usuario | Sí (Bearer) | `201 Created` |
| `PATCH` | `/api/v1/recipes/{id}` | Actualiza parcialmente una receta existente del usuario | Sí (Bearer) | `200 OK` |
| `DELETE` | `/api/v1/recipes/{id}` | Elimina una receta existente del usuario | Sí (Bearer) | `204 No Content` |


## Manejo de errores
La API utiliza un `GlobalExceptionHandler` centralizado que devuelve respuestas estructuradas:

```json
{
  "code": "RECIPE_NOT_FOUND",
  "error": "Not Found",
  "message": "Receta no encontrada",
  "timestamp": "2026-12-03T15:30:00Z",
  "status": 404
}
```
## Ejemplos de uso

### REGISTER:
```
curl -X POST http://localhost:8080/api/v1/auth/register   -H "Content-Type: application/json"   -d '{
    "username": "patricia23",
    "password": "prueba123",
    "firstname": "Pati",
    "lastname": "Olmaj",
    "country": "Spain"
  }'
```
Ejemplo de respuesta: 

<img width="572" height="33" alt="image" src="https://github.com/user-attachments/assets/2ccdef8c-7aa4-4009-b9ea-3a2df7a5f007" />


### LOGIN:
```
curl -i -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "patricia23",
    "password": "prueba123"
  }'
```
Ejemplo de respuesta: 
<img width="1092" height="174" alt="image" src="https://github.com/user-attachments/assets/7e5538fc-ac84-4211-a8cd-560ca4226fc0" />

### CREATE RECIPE:
```
curl -i -X POST http://localhost:8080/api/v1/recipes \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer AQUI_TOKEN" \
  -d '{
    "name": "Tortitas de avena",
    "category": "BREAKFAST",
    "ingredients": "Avena, platano, huevo, canela",
    "instructions": "Mezclar todos los ingredientes y cocinar en una sarten antiadherente."
  }'
```
Ejemplo de respuesta:

<img width="1358" height="169" alt="image" src="https://github.com/user-attachments/assets/903784eb-589b-421f-b332-1b3423a3b3db" />


### GET RECIPE:
```
curl -i -X GET http://localhost:8080/api/v1/me/recipes/1 \
  -H "Authorization: Bearer AQUI_TOKEN"
```
Ejemplo de respuesta:

<img width="1354" height="170" alt="image" src="https://github.com/user-attachments/assets/d45475c0-c53a-48f9-bbb9-b166de975970" />

### GET ALL RECIPES:
```
curl -i -X GET http://localhost:8080/api/v1/me/recipes \
  -H "Authorization: Bearer AQUI_TOKEN"
```
Ejemplo de respuesta:

<img width="1893" height="179" alt="image" src="https://github.com/user-attachments/assets/18b7365c-759e-40c4-8365-fb8725f6ce5f" />

## UPDATE RECIPE:
```
curl -i -X PATCH http://localhost:8080/api/v1/recipes/1 \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer AQUI_TOKEN" \
  -d '{
    "name": "Tortitas de avena y cacao",
    "ingredients": "Avena, platano, huevo, canela, cacao puro"
  }'
```
Ejemplo de respuesta:

<img width="1488" height="170" alt="image" src="https://github.com/user-attachments/assets/82b37870-6115-46d3-9496-4925fa5a41e2" />

### DELETE RECIPE: 
```
curl -i -X DELETE http://localhost:8080/api/v1/recipes/1 \
  -H "Authorization: Bearer AQUI_TOKEN"
```
Ejemplo de respuesta:

<img width="484" height="121" alt="image" src="https://github.com/user-attachments/assets/e9614f9d-ff19-47c7-b18a-352bc0cbdecc" />




  


