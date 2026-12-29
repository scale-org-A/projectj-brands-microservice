# Seguridad JWT - Brands Microservice

## 📋 Resumen

Este microservicio implementa **autenticación stateless con JWT** (JSON Web Tokens). La autenticación se realiza en el **monolito**, que genera el token. El microservicio **solo valida** el token usando el mismo secreto compartido.

---

## 🔐 Arquitectura de Seguridad

### Flujo de Autenticación

```
┌─────────┐          ┌──────────┐          ┌──────────────┐
│ Cliente │          │ Monolito │          │ Microservicio│
└────┬────┘          └────┬─────┘          └──────┬───────┘
     │                    │                        │
     │ 1. POST /login     │                        │
     │   (user/pass)      │                        │
     ├───────────────────>│                        │
     │                    │                        │
     │ 2. JWT Token       │                        │
     │<───────────────────┤                        │
     │                    │                        │
     │ 3. GET /api/v1/brands                       │
     │    Authorization: Bearer {token}            │
     ├────────────────────────────────────────────>│
     │                    │                        │
     │                    │   4. Valida JWT        │
     │                    │      (mismo secret)    │
     │                    │                        │
     │ 5. Respuesta (200 OK con datos)             │
     │<────────────────────────────────────────────┤
     │                    │                        │
```

### Características Clave

- ✅ **Stateless**: No se guarda sesión en memoria ni base de datos
- ✅ **Independiente**: Microservicio valida tokens localmente (sin HTTP call al monolito)
- ✅ **Shared Secret**: Mismo secreto en ambos proyectos para firma HMAC-SHA512
- ✅ **Roles y Permisos**: Extraídos del token JWT para autorización

---

## 🛠️ Implementación

### Archivos Creados

1. **JwtUtils.java** (`infrastructure/security/`)
   - Valida tokens JWT
   - Extrae username, roles, permisos
   - Verifica expiración
   - **NO genera tokens** (solo el monolito lo hace)

2. **JwtAuthenticationFilter.java** (`infrastructure/security/`)
   - Intercepta cada request HTTP
   - Extrae token del header `Authorization: Bearer {token}`
   - Valida token con JwtUtils
   - Establece autenticación en SecurityContext

3. **SecurityConfig.java** (`config/`)
   - Configura Spring Security
   - Endpoints públicos: `/actuator/**`, `/swagger-ui/**`, `/v3/api-docs/**`
   - Endpoints protegidos: Todos los demás requieren JWT válido
   - Sesión: STATELESS (sin cookies ni sesión en servidor)

### Configuración

**application.properties** (Microservicio):
```properties
jwt.secret=default-secret-must-be-at-least-thirty-two-chars-long
jwt.expiration=86400000
```

**application.properties** (Monolito):
```properties
jwt.secret=default-secret-must-be-at-least-thirty-two-chars-long
jwt.expiration=86400000
```

⚠️ **IMPORTANTE**: Ambos proyectos deben usar el **MISMO** `jwt.secret`

---

## 🧪 Cómo Probar

### 1. Iniciar Monolito y Microservicio

```bash
# Terminal 1 - Monolito (puerto 8080)
cd c:\Proyectos\projectj_java
mvn spring-boot:run

# Terminal 2 - Microservicio (puerto 8081)
cd c:\Proyectos\projectj-brands-microservice
mvn spring-boot:run
```

### 2. Login en el Monolito

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123"
  }'
```

**Respuesta esperada:**
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJhZG1pbiIsInJvbGVzIjpbIlJPTEVfQURNSU4iXSwicGVybWlzc2lvbnMiOlsiUkVBRF9VU0VSUyIsIldSSVRFX1VTRVJTIL0uLi4",
  "username": "admin",
  "roles": ["ROLE_ADMIN"],
  "permissions": ["READ_USERS", "WRITE_USERS"]
}
```

### 3. Usar el Token en el Microservicio

```bash
# SIN Token (debe fallar con 401 Unauthorized)
curl http://localhost:8081/api/v1/brands

# CON Token (debe funcionar con 200 OK)
curl http://localhost:8081/api/v1/brands \
  -H "Authorization: Bearer eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJhZG1pbiIsInJvbGVzIjpbIlJPTEVfQURNSU4iXSwicGVybWlzc2lvbnMiOlsiUkVBRF9VU0VSUyIsIldSSVRFX1VTRVJTIL0uLi4"
```

### 4. Verificar Endpoints Públicos (sin token)

```bash
# Actuator Health (público)
curl http://localhost:8081/actuator/health

# Swagger UI (público)
curl http://localhost:8081/swagger-ui.html
```

---

## 🔍 Detalles Técnicos

### Estructura del JWT Token

**Header:**
```json
{
  "alg": "HS512",
  "typ": "JWT"
}
```

**Payload:**
```json
{
  "sub": "admin",
  "roles": ["ROLE_ADMIN"],
  "permissions": ["READ_USERS", "WRITE_USERS"],
  "iat": 1623456789,
  "exp": 1623543189
}
```

**Signature:**
```
HMACSHA512(
  base64UrlEncode(header) + "." + base64UrlEncode(payload),
  jwt.secret
)
```

### Validación del Token

El microservicio valida:
1. ✅ **Firma criptográfica**: `HMAC(token, secret)` debe coincidir
2. ✅ **Expiración**: `exp` no debe haber pasado
3. ✅ **Formato**: Debe tener 3 partes separadas por puntos (header.payload.signature)

---

## 🔒 Seguridad

### Endpoints Públicos
- `/actuator/**` - Métricas y health checks
- `/swagger-ui/**` - Documentación API
- `/v3/api-docs/**` - OpenAPI spec

### Endpoints Protegidos (requieren JWT)
- `/api/v1/brands/**` - CRUD de marcas
- Cualquier otro endpoint no listado arriba

### Controles de Seguridad
- ✅ CSRF deshabilitado (stateless API)
- ✅ Sesiones deshabilitadas (STATELESS)
- ✅ Tokens validados en cada request
- ✅ Roles y permisos extraídos del token

---

## 🚨 Troubleshooting

### Error 401 Unauthorized

**Causa:** Token inválido, expirado o no enviado

**Soluciones:**
1. Verificar que el header sea `Authorization: Bearer {token}`
2. Verificar que el token no haya expirado (24h por defecto)
3. Verificar que `jwt.secret` sea el mismo en ambos proyectos
4. Hacer login nuevamente para obtener un token fresco

### Error 403 Forbidden

**Causa:** Token válido pero sin permisos suficientes

**Soluciones:**
1. Verificar que el usuario tenga los roles necesarios
2. Usar un usuario con permisos de ADMIN

### Token no se valida correctamente

**Causa:** `jwt.secret` diferente entre monolito y microservicio

**Solución:**
```bash
# Verificar monolito
grep jwt.secret c:\Proyectos\projectj_java\src\main\resources\application.properties

# Verificar microservicio
grep jwt.secret c:\Proyectos\projectj-brands-microservice\src\main\resources\application.properties

# Deben ser IDÉNTICOS
```

---

## 📚 Referencias

- [JWT.io](https://jwt.io/) - Debugger de tokens JWT
- [Spring Security Docs](https://docs.spring.io/spring-security/reference/)
- [JJWT Library](https://github.com/jwtk/jjwt)

---

## ✅ Checklist de Implementación

- [x] Dependencias agregadas (Spring Security, JJWT)
- [x] JwtUtils.java creado (validador)
- [x] JwtAuthenticationFilter.java creado (interceptor)
- [x] SecurityConfig.java creado (configuración)
- [x] jwt.secret agregado en application.properties (microservicio)
- [x] jwt.secret agregado en application.properties (monolito)
- [ ] Pruebas manuales con Postman/curl
- [ ] Pruebas unitarias de JwtUtils
- [ ] Pruebas de integración del filtro

**Implementado por:** GitHub Copilot  
**Fecha:** 2026-04-12
