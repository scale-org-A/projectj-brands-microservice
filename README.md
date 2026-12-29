# Brands Microservice 🏷️

Microservicio independiente de Marcas (Brands) construido con arquitectura hexagonal y seguridad JWT.

## 📋 Características

- ✅ **Arquitectura Hexagonal** - Separación clara entre capas (Domain, Application, Infrastructure, API)
- ✅ **Spring Boot 3.5.3** - Framework base
- ✅ **Java 21** - Versión LTS
- ✅ **Seguridad JWT** - Autenticación stateless con tokens
- ✅ **MySQL** - Base de datos relacional
- ✅ **MapStruct** - Mapeo de objetos automático
- ✅ **OpenAPI/Swagger** - Documentación interactiva con Bearer Auth
- ✅ **Spring Data JPA** - Persistencia con repositorios
- ✅ **Lombok** - Reducción de código boilerplate
- ✅ **Docker** - Contenedorización completa
- ✅ **Health Checks** - Monitoreo con Actuator

## 🚀 Inicio Rápido

### 🐳 Opción 1: Docker (Recomendado para Desarrollo)

**Requisitos**: Docker y Docker Compose instalados

```bash
# Levantar todos los servicios (MySQL + Microservicio)
docker-compose up -d

# Ver logs
docker-compose logs -f brands-service

# Detener servicios
docker-compose down

# Detener y eliminar volúmenes (⚠️ borra la base de datos)
docker-compose down -v
```

**Modo Desarrollo** (con debug remoto en puerto 5005):
```bash
docker-compose -f docker-compose.yml -f docker-compose.dev.yml up
```

URLs disponibles después de iniciar:
- **API Base**: http://localhost:8081/api/v1/brands
- **Swagger UI**: http://localhost:8081/swagger-ui.html
- **Health Check**: http://localhost:8081/actuator/health
- **MySQL**: localhost:3307 (user: brands_user, pass: brands_pass)

---

### Variables de Entorno (Docker)

```bash
# Database
SPRING_DATASOURCE_URL=jdbc:mysql://brands-mysql:3306/projectj_brands
SPRING_DATASOURCE_USERNAME=brands_user
SPRING_DATASOURCE_PASSWORD=brands_pass

# JWT (MISMO secret que el monolito)
JWT_SECRET=default-secret-must-be-at-least-thirty-two-chars-long
JWT_EXPIRATION=86400000

# JPA
SPRING_JPA_HIBERNATE_DDL_AUTO=update
SPRING_JPA_SHOW_SQL=true
```

### application.properties (Ejecución Local)

```properties
# Server
server.port=8081

# Database
spring.datasource.url=jdbc:mysql://localhost:3306/projectj_brands
spring.datasource.username=root
spring.datasource.password=

# JWT Configuration
jwt.secret=default-secret-must-be-at-least-thirty-two-chars-long
jwt.expiration=86400000-dev.properties** (ajustar credenciales si es necesario)

3. **Compilar y ejecutar**:
```bash
mvn clean install
mvn spring-boot:run
```

O ejecutar el JAR directamente:
```bash
java -jar target/brands-microservice-0.0.1-SNAPSHOT.jar
```

## 🔧 Configuración
🔐 Autenticación

Todos los endpoints de `/api/v1/brands/**` requieren autenticación JWT.

**Obtener token** (login en el monolito):
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username": "admin", "password": "admin123"}'
```

**Usar token en peticiones**:
```bash
curl http://localhost:8081/api/v1/brands \
  -H "Authorization: Bearer eyJhbGciOiJIUzUxMiJ9..."
```

### Brands API (🔒 Requiere JWT)

| Método | Endpoint | Descripción | Auth |
|--------|----------|-------------|------|
| GET | `/api/v1/brands` | Listar todas las marcas (paginado) | 🔒 JWT |
| GET | `/api/v1/brands/active` | Listar marcas activas (paginado) | 🔒 JWT |
| GET | `/api/v1/brands/{id}` | Obtener marca por ID | 🔒 JWT |
| POST | `/api/v1/brands` | Crear nueva marca | 🔒 JWT |
| PU1. Obtener Token JWT del Monolito

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123"
  }'
```

Respuesta:
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "username": "admin",
  "roles": ["ROLE_ADMIN"]
}
```

### 2. Crear una Marca

```bash
TOKEN="eyJhbGciOiJIUzUxMiJ9..."  # Token del paso anterior

curl -X POST http://localhost:8081/api/v1/brands \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN
| Método | Endpoint | Descripción | Auth |
|--------|----------|-------------|------|
| GET | `/actuator/health` | Estado del servicio | ✅ Público |
| GET | `/actuator/info` | Información del servicio | ✅ Público |
| GET | `/actuator/metrics` | Métricas del servicio | ✅ Público |

### Documentación API

- **Swagger UI**: `http://localhost:8081/swagger-ui.html` (✅ Público)
- **OpenAPI JSON**: `http://localhost:8081/v3/api-docs` (✅ Público)

💡 **Tip**: En Swagger UI, haz clic en el botón "Authorize" 🔓 para ingresar tu token JWT

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/v1/brands` | Listar todas las marcas (paginado) |
| GET | `/api/v1/brands/{id}` | Obtener marca por ID |
| POST | `/api/v1/brands` | Crear nueva marca |
| PUT | `/api/v1/brands/{id}` | Actualizar marca |
| DELETE | `/api/v1/brands/{id}` | Eliminar marca (soft delete) |

### Actuator Endpoints

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/actuator/health` | Estado del servicio |
| GET | `/actuator/info` | Información del servicio |
| GET | `/actuator/metrics` | Métricas del servicio |

### Documentación API

- **Swagger UI**: `http://localhost:8081/swagger-ui.html`
- **OpenAPI JSON**: `http://localhost:8081/api-docs`

## 🧪 Ejemplos de Uso

### Crear una Marca

```bash
curl -X POST http://localhost:8081/api/v1/brands \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Nike",
    "description": "Marca deportiva global"
  }'
```

**Respuesta**:
```json
{
  "success": true,
  "message": "Brand created successfully",
  "data": {
    "id": 1,
    "name": "Nike",
    "description": "Marca deportiva global",
    "status": 1,
    "createdAt": "2026-04-10T21:58:42",
    "updatedAt": "2026-04-10T21:58:42"
  }
}
```

### Listar Marcas (Paginado)

```bash
curl "http://localhost:8081/api/v1/brands?page=0&size=20"
```

**Respuesta**:
```json
{
  "success": true,
  "message": "Brands retrieved successfully",
  "data": [
    {
      "id": 1,
      "name": "Nike",
      "description": "Marca deportiva global",
      "status": 1,
      "createdAt": "2026-04-10T21:58:42",
      "updatedAt": "2026-04-10T21:58:42"
    }
  ],
  "totalElements": 1,
  "totalPages": 1,
  "page": 0,
  "size": 20
}
```

### Obtener Marca por ID

```bash
curl http://localhost:8081/api/v1/brands/1
```

### Actualizar Marca

```bash
curl -X PUT http://localhost:8081/api/v1/brands/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Nike Updated",
    "description": "Marca deportiva internacional",
    "status": 1
  }'
```

### Eliminar Marca (Soft Delete)

```bash
curl -X DELETE http://localhost:8081/api/v1/brands/1
```

## 📦 Estructura del Proyecto

```
src/main/java/com/projectj/brands/
├── BrandsApplication.java          # Clase principal
├── api/                            # Capa de API (Controllers)
│   ├── controller/
│   ├── dto/
│   ├── handler/
│   └── mapper/
├── application/                    # Capa de Aplicación (Use Cases)
│   ├── service/
│   └── usecase/
├── domain/                         # Capa de Dominio (Lógica de Negocio)
│   ├── model/
│   ├── exception/
│   └── port/
├── infrastructure/                 # Capa de Infraestructura (Adaptadores)
│   └── persistence/
│       ├── adapter/
│       ├── entity/
│       ├── mapper/
│       └── repository/
├── config/                         # Configuración
│   └── dto/
└── shared/                         # Utilidades compartidas
    ├── response/
    └── exception/
```

## 🔄 Integración con Monolito

### Estrategia de Autenticación

Este microservicio **NO tiene** su propia autenticación. Utiliza JWT tokens generados por el monolito:

1. **Cliente** → Login al **Monolito** (puerto 8080) → Recibe JWT
2. **Cliente** → Petición al **Microservicio** (puerto 8081) con JWT
3. **Microservicio** → Valida JWT localmente (mismo secret)

```properties
# IMPORTANTE: Mismo secret en ambos proyectos
# Monolito (projectj_java) application.properties:
jwt.secret=default-secret-must-be-at-least-thirty-two-chars-long

# Microservicio (brands-microservice) application.properties:
jwt.secret=default-secret-must-be-at-least-thirty-two-chars-long
```

Ver [SEGURIDAD_JWT.md](SEGURIDAD_JWT.md) para detalles completos.

## 🧪 Testing

```bash
# Ejecutar tests unitarios
mvn test

# Ejecutar tests con coverage
mvn clean test jacoco:report

# Ver reporte de coverage
open target/

### Construcción de la Imagen

```bash
# Build de la imagen
docker build -t brands-microservice:latest .

# Run del contenedor standalone
docker run -d \
  -p 8081:8081 \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://host.docker.internal:3306/projectj_brands \
  -e SPRING_DATASOURCE_USERNAME=root \
  -e SPRING_DATASOURCE_PASSWORD=root123 \
  --name brands-service \
  brands-microservice:latest
```

### Docker Compose (Recomendado)

```bash
# Levantar todo el stack (MySQL + Microservicio)
docker-compose up -d

**Causa**: Base de datos no creada o Hibernate no tiene permisos

**Solución**:
```sql
CREATE DATABASE projectj_brands CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Verificar `spring.jpa.hibernate.ddl-auto=update` en application.properties

---

### Error: "Unsatisfied dependency BrandApiMapper"

**Causa**: MapStruct no ha generado las implementaciones

**Solución**:
```bash
mvn clean compile
```

---

### Error 401 Unauthorized en Swagger

**Causa**: Token JWT no ingresado o expirado

**Solución**:
1. Haz login en el monolito para obtener un token
2. En Swagger UI, clic en botón "Authorize" 🔓
3. Pegar el token (sin "Bearer", Swagger lo agrega automáticamente)

---

### Docker: "Connection refused" al conectar a MySQL

**Causa**: Microservicio inicia antes de que MySQL esté listo

**Solución**: El `docker-compose.yml` ya incluye `healthcheck` y `depends_on` para esperar a MySQL. Si persiste:
```bash
docker-compose restart brands-service
```

---

### Boot tarda mucho en Docker

**Causa**: JPA está escaneando todas las entidades al inicio

**Solución**: Usar profile de producción con `ddl-auto=validate`:
```bash
docker-compose exec brands-service sh -c 'export SPRING_PROFILES_ACTIVE=prod'
docker-compose restart brands-servic
docker-compose down

# Detener y eliminar volúmenes (⚠️ elimina datos de BD)
docker-compose down -v
```

### Multi-file Compose (Desarrollo)

```bash
# Modo desarrollo con debug remoto habilitado
docker-compose -f docker-compose.yml -f docker-compose.dev.yml up

# Conectar debugger remoto en puerto 5005
```

### Comandos Útiles Docker

```bash
# Ver logs del microservicio
docker logs -f brands-service

# Inspeccionar salud del contenedor
docker inspect brands-service | grep -A 10 Health

# Acceder a la base de datos desde host
mysql -h 127.0.0.1 -P 3307 -u brands_user -pbrands_pass projectj_brands

# Ver recursos consumidos
docker stats brands-service brands-mysql
FROM eclipse-temurin:21-jre-alpine
COPY target/brands-microservice-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

## 📝 Notas

- El microservicio utiliza **soft delete** para las marcas
- Los campos `createdAt`, `updatedAt` y `deletedAt` se manejan automáticamente
- La validación de entrada se realiza con Bean Validation (`@Valid`)
- Todas las respuestas siguen el formato `ApiReturn` y `PagedApiReturn`

## 🛠️ Troubleshooting

### Error: "Table 'projectj_brands.brands' doesn't exist"

Verificar que:
1. La base de datos `projectj_brands` existe
2. La configuración en `application.properties` es correcta
3. Hibernate tiene permisos para crear tablas (`ddl-auto=update`)

### Error: "Unsatisfied dependency BrandApiMapper"

Recompilar el proyecto para regenerar los mappers de MapStruct:
```bash
mvn clean compile
```

---

**Autor**: ProjectJ Team  
**Versión**: 0.0.1-SNAPSHOT  
**Fecha**: Abril 2026


## ?? Documentaci�n Adicional

- [ARQUITECTURA_VALIDADA.md](ARQUITECTURA_VALIDADA.md) - An�lisis de arquitectura hexagonal y decisiones de dise�o
- [SEGURIDAD_JWT.md](SEGURIDAD_JWT.md) - Implementaci�n detallada de seguridad JWT
- [Dockerfile](Dockerfile) - Multi-stage build optimizado
- [docker-compose.yml](docker-compose.yml) - Stack completo con MySQL
- [docker-compose.dev.yml](docker-compose.dev.yml) - Configuraci�n para desarrollo local

## ?? Contribuci�n

Para contribuir al proyecto:

1. Fork el repositorio
2. Crear branch de feature (`git checkout -b feature/nueva-funcionalidad`)
3. Commit cambios (`git commit -am 'Agregar nueva funcionalidad'`)
4. Push al branch (`git push origin feature/nueva-funcionalidad`)
5. Crear Pull Request

## ?? Licencia

Este proyecto es parte del ecosistema ProjectJ.

---

**�ltima actualizaci�n**: Abril 2026 | **Versi�n**: 0.0.1-SNAPSHOT
**Stack**: Java 21 | Spring Boot 3.5.3 | MySQL 8 | Docker | JWT

