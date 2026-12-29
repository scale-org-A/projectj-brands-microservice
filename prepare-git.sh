#!/bin/bash
# Script para hacer commit de todos los cambios y preparar para push a GitHub

echo "🚀 Preparando repositorio para GitHub..."

# 1. Agregar .gitignore primero
git add .gitignore
git add .dockerignore

# 2. Agregar archivos Docker
git add Dockerfile
git add docker-compose.yml
git add docker-compose.dev.yml

# 3. Agregar documentación
git add README.md
git add ARQUITECTURA_VALIDADA.md
git add SEGURIDAD_JWT.md
git add GIT_GUIDE.md

# 4. Agregar código fuente modificado (sin target/)
git add pom.xml
git add src/

# 5. Verificar qué se va a commitear
echo ""
echo "📝 Archivos a commitear:"
git status --short

echo ""
read -p "¿Continuar con el commit? (y/n): " -n 1 -r
echo
if [[ $REPLY =~ ^[Yy]$ ]]
then
    # 6. Hacer commit
    git commit -m "feat: Implementación completa de Brands Microservice con Docker y JWT

    Highlights:
    - ✅ Arquitectura hexagonal (Domain, Application, Infrastructure, API)
    - ✅ Seguridad JWT (validación de tokens del monolito)
    - ✅ Docker multi-stage build optimizado
    - ✅ Docker Compose para desarrollo local
    - ✅ Swagger UI con Bearer Auth configuration
    - ✅ Spring Boot 3.5.3 + Java 21
    - ✅ MySQL database con JPA
    - ✅ MapStruct para mapeo de objetos
    - ✅ Health checks con Actuator
    - ✅ Documentación completa (README, ARQUITECTURA, SEGURIDAD, GIT_GUIDE)
    
    Technical Details:
    - PageQuery/PageResult movidos a domain/model (arquitectura validada)
    - Mapper refactorizado (solo transforma, no ejecuta lógica)
    - Controller con estilo consistente (inline, compacto)
    - JWT shared secret con monolito para validación stateless
    - OpenApiConfig con SecurityScheme para Bearer tokens
    - .gitignore y .dockerignore configurados
    
    Docker:
    - Multi-stage build (eclipse-temurin:21-jdk-alpine + jre-alpine)
    - Health checks integrados
    - Variables de entorno configurables
    - Volúmenes persistentes para MySQL
    - Network bridge para comunicación entre servicios
    
    Files:
    - Dockerfile (multi-stage optimizado)
    - docker-compose.yml (producción)
    - docker-compose.dev.yml (desarrollo con debug remoto)
    - GIT_GUIDE.md (guía completa de Git)
    - ARQUITECTURA_VALIDADA.md (análisis arquitectónico)
    - SEGURIDAD_JWT.md (implementación JWT detallada)
    "

    echo ""
    echo "✅ Commit realizado exitosamente!"
    echo ""
    echo "📤 Ahora puedes hacer push a GitHub con:"
    echo "   git remote add origin https://github.com/TU_USUARIO/projectj-brands-microservice.git"
    echo "   git push -u origin master"
    echo ""
    echo "   O si ya existe el remote:"
    echo "   git push origin master"
else
    echo "❌ Commit cancelado"
fi
