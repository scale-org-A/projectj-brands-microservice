# 🚀 Quick Start - Brands Microservice

Esta guía te permite levantar el microservicio en **menos de 2 minutos** usando Docker.

---

## ⚡ Inicio Rápido (Docker)

### 1. Levantar el Microservicio

```bash
cd c:\Proyectos\projectj-brands-microservice

# Levantar MySQL + Microservicio
docker-compose up -d

# Ver logs
docker-compose logs -f brands-service
```

### 2. Verificar que está funcionando

**Health Check:**
```bash
curl http://localhost:8081/actuator/health
```

Esperado:
```json
{
  "status": "UP"
}
```

**Swagger UI:**  
Abrir en navegador: http://localhost:8081/swagger-ui.html

---

## 🔐 Autenticación JWT

### 1. Obtener Token del Monolito

⚠️ **IMPORTANTE**: El monolito debe estar ejecutándose en puerto 8080

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username": "admin", "password": "admin123"}'
```

Respuesta:
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJhZG1pbiIs...",
  "username": "admin",
  "roles": ["ROLE_ADMIN"]
}
```

### 2. Usar el Token en Swagger

1. Abre http://localhost:8081/swagger-ui.html
2. Clic en **"Authorize"** 🔓 (botón verde arriba a la derecha)
3. Pegar el token (sin "Bearer", Swagger lo agrega automáticamente)
4. Clic en **"Authorize"** y luego **"Close"**
5. Ahora puedes probar todos los endpoints

### 3. Usar el Token con curl

```bash
TOKEN="eyJhbGciOiJIUzUxMiJ9..."  # Tu token aquí

# Listar todas las marcas
curl http://localhost:8081/api/v1/brands \
  -H "Authorization: Bearer $TOKEN"

# Crear una marca
curl -X POST http://localhost:8081/api/v1/brands \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"name": "Nike", "description": "Marca deportiva"}'
```

---

## 🗄️ Acceder a MySQL

```bash
# Desde terminal
mysql -h 127.0.0.1 -P 3307 -u brands_user -pbrands_pass projectj_brands

# Desde DBeaver/MySQL Workbench
Host: 127.0.0.1
Port: 3307
Database: projectj_brands
Username: brands_user
Password: brands_pass
```

---

## 🛑 Detener el Microservicio

```bash
# Detener servicios
docker-compose down

# Detener y ELIMINAR datos (⚠️ borra la base de datos)
docker-compose down -v
```

---

## 🔄 Reiniciar después de cambios en código

```bash
# Rebuild y restart
docker-compose up -d --build

# Ver logs
docker-compose logs -f brands-service
```

---

## 📊 URLs Importantes

| Servicio | URL | Descripción |
|----------|-----|-------------|
| **Swagger UI** | http://localhost:8081/swagger-ui.html | Documentación interactiva |
| **Health Check** | http://localhost:8081/actuator/health | Estado del servicio |
| **API Base** | http://localhost:8081/api/v1/brands | Endpoint principal |
| **OpenAPI JSON** | http://localhost:8081/v3/api-docs | Spec OpenAPI |
| **MySQL** | 127.0.0.1:3307 | Base de datos |

---

## ⚠️ Troubleshooting

### Error: "Connection refused" al acceder a MySQL

**Solución**: Esperar 30 segundos a que MySQL inicie completamente
```bash
docker-compose logs brands-mysql
```

### Error: "401 Unauthorized" en Swagger

**Solución**: Obtener token del monolito y autenticarse en Swagger (botón "Authorize")

### Microservicio no inicia

**Solución**: Ver logs detallados
```bash
docker-compose logs -f brands-service
```

---

## 📚 Documentación Completa

- [README.md](README.md) - Documentación completa del proyecto
- [SEGURIDAD_JWT.md](SEGURIDAD_JWT.md) - Detalles de autenticación JWT
- [ARQUITECTURA_VALIDADA.md](ARQUITECTURA_VALIDADA.md) - Análisis de arquitectura
- [GIT_GUIDE.md](GIT_GUIDE.md) - Guía de Git para el repositorio

---

**¿Listo?** 🎉 Ya puedes empezar a usar el microservicio de marcas con Docker.
