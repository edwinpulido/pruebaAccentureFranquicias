# API de Franquicias

API reactiva para gestionar franquicias, sucursales y productos. Fue desarrollada con **Spring Boot + WebFlux**, usa **PostgreSQL** con **R2DBC** y se puede ejecutar en entorno local con Docker.

## Qué incluye
- Crear una franquicia.
- Agregar una sucursal a una franquicia.
- Agregar un producto a una sucursal.
- Eliminar un producto de una sucursal.
- Actualizar el stock de un producto.
- Consultar el producto con más stock por cada sucursal de una franquicia.
- Extras: actualizar el nombre de la franquicia, de la sucursal y del producto.

## Tecnologías
- Java 17
- Spring Boot 4 (WebFlux)
- Spring Data R2DBC
- PostgreSQL
- Gradle
- Docker / Docker Compose
- Terraform (infraestructura en AWS, punto extra)

## Requisitos previos
### Para ejecutar con Docker (recomendado)
- Docker Desktop o Docker Engine
- Docker Compose (`docker compose`)

### Para ejecutar sin Docker
- Java 17
- PostgreSQL en ejecución
- Gradle (o usar el wrapper incluido: `gradlew.bat` / `./gradlew`)

## Ejecutar la aplicación en local (con Docker)
1. Clona el repositorio y entra a la carpeta del proyecto:

```bash
git clone [https://github.com/edwinpulido/pruebaAccentureFranquicias](https://github.com/edwinpulido/pruebaAccentureFranquicias)
cd pruebaAccentureFranquicias
```

2. (Opcional) Crea un archivo `.env` en la raíz del proyecto para personalizar los valores. Si no lo creas, se usan los valores por defecto:

```env
DB_NAME=franchises_db
DB_USER=postgres
DB_PASSWORD=postgres
DB_PORT=5432
SERVER_PORT=8080
```

3. Levanta la aplicación y la base de datos:

```bash
docker compose up --build
```

Esto inicia:
- **PostgreSQL** en el puerto `5432` (o el definido en `DB_PORT`).
- **API** en `http://localhost:8080` (o el puerto definido en `SERVER_PORT`).

El script `init.sql` inicializa el esquema al crear por primera vez el volumen de datos de PostgreSQL (`franquicias_pgdata`). Si modificas `init.sql` después, recrea el volumen con `docker compose down -v` antes de volver a levantar.

4. Para detener la aplicación (conservando los datos en el volumen):

```bash
docker compose down
```

Si quieres detener y **borrar todos los datos** de la base de datos:

```bash
docker compose down -v
```

## Ejecutar la aplicación en local (sin Docker)
1. Asegúrate de tener PostgreSQL corriendo y una base de datos creada (por defecto `franchises_db`).

2. Crea las tablas ejecutando el script `init.sql` en tu base de datos.

3. Configura las variables de entorno (o usa los valores por defecto):

- `DB_HOST` (por defecto `localhost`)
- `DB_PORT` (por defecto `5432`)
- `DB_NAME` (por defecto `franchises_db`)
- `DB_USER` (por defecto `postgres`)
- `DB_PASSWORD` (por defecto `postgres`)

4. Ejecuta la aplicación:

En Windows:
```powershell
gradlew.bat bootRun
```

En Linux/Mac:
```bash
./gradlew bootRun
```

La API quedará disponible en `http://localhost:8080`.

## Verificar que la aplicación funciona
- Documentación interactiva (Swagger): `http://localhost:8080/swagger-ui.html`

Ejemplo rápido (crear una franquicia):

En Linux/Mac o Bash:
```bash
curl -X POST http://localhost:8080/api/v1/franchise \
  -H "Content-Type: application/json" \
  -d '{"name":"Mi Franquicia"}'
```

En Windows PowerShell:
```powershell
Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/v1/franchise" `
  -ContentType "application/json" `
  -Body '{"name":"Mi Franquicia"}'
```

## Endpoints principales

### Franquicias
- `POST /api/v1/franchise` → Crear franquicia.
- `PUT /api/v1/franchise/{id}` → Actualizar nombre de la franquicia.
- `GET /api/v1/franchise/{franchiseId}/products/stock` → Obtener el producto con más stock por sucursal para una franquicia.

### Sucursales
- `POST /api/v1/branch/{franchiseId}` → Crear sucursal en una franquicia.
- `PUT /api/v1/branch/{branchId}` → Actualizar nombre de la sucursal.

### Productos
- `POST /api/v1/product/{branchId}/product` → Agregar producto a una sucursal.
- `PATCH /api/v1/product/{productId}/name` → Actualizar nombre del producto.
- `PATCH /api/v1/product/{productId}/stock` → Actualizar stock del producto.
- `DELETE /api/v1/product/{productId}` → Eliminar producto.

## Ejemplos de cuerpo (JSON)

Crear sucursal:
```json
{
  "name": "Sucursal Centro"
}
```

Crear producto:
```json
{
  "name": "Café",
  "stock": 50
}
```

Actualizar stock:
```json
{
  "stock": 120
}
```

## Ejecutar pruebas
En Windows:
```powershell
gradlew.bat test
```

En Linux/Mac:
```bash
./gradlew test
```

## Infraestructura como código (Terraform) - extra
El proyecto incluye una definición de Terraform en `infra/terraform` para aprovisionar una base de datos PostgreSQL en AWS (RDS).

Requisitos:
- Terraform instalado
- Credenciales de AWS configuradas
- Variable de contraseña de BD: `TF_VAR_db_password`

Comandos:
```bash
cd infra/terraform
terraform init
terraform plan
terraform apply
```

Al finalizar, Terraform entrega salidas como `db_host`, `db_port` y `db_name`. Ten en cuenta que la instancia RDS se configura en red privada (`publicly_accessible = false`), por lo que para ejecución local directa desde tu equipo se recomienda usar PostgreSQL con Docker o en local.

## Estructura del proyecto
```text
pruebaAccentureFranquicias/
├── src/main/java/com/prueba/franquicisas/
│   ├── controller/   # Endpoints de la API
│   ├── service/      # Lógica de negocio
│   ├── repository/   # Acceso a datos (R2DBC)
│   ├── model/        # Entidades
│   ├── dto/          # Objetos de entrada/salida
│   └── exception/    # Manejo de errores
├── src/test/java/    # Pruebas
├── infra/terraform/  # Infraestructura como código
├── docker-compose.yml
├── Dockerfile
├── init.sql
└── README.md
```