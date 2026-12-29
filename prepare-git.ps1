# PowerShell script para preparar repositorio para GitHub
# Uso: .\prepare-git.ps1

Write-Host "🚀 Preparando repositorio para GitHub..." -ForegroundColor Cyan

# 1. Agregar .gitignore primero
Write-Host "`n📁 Agregando archivos de configuración..." -ForegroundColor Yellow
git add .gitignore
git add .dockerignore

# 2. Agregar archivos Docker
Write-Host "🐳 Agregando archivos Docker..." -ForegroundColor Yellow
git add Dockerfile
git add docker-compose.yml
git add docker-compose.dev.yml

# 3. Agregar documentación
Write-Host "📚 Agregando documentación..." -ForegroundColor Yellow
git add README.md
git add ARQUITECTURA_VALIDADA.md
git add SEGURIDAD_JWT.md
git add GIT_GUIDE.md

# 4. Agregar código fuente modificado (sin target/)
Write-Host "💻 Agregando código fuente..." -ForegroundColor Yellow
git add pom.xml
git add src/

# 5. Verificar qué se va a commitear
Write-Host "`n📝 Archivos a commitear:" -ForegroundColor Green
git status --short

Write-Host "`n"
$confirmation = Read-Host "¿Continuar con el commit? (Y/N)"

if ($confirmation -eq 'Y' -or $confirmation -eq 'y') {
    Write-Host "`n✍️ Haciendo commit..." -ForegroundColor Yellow
    
    # 6. Hacer commit
    git commit -m @"
feat: Implementación completa de Brands Microservice con Docker y JWT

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
"@

    if ($LASTEXITCODE -eq 0) {
        Write-Host "`n✅ Commit realizado exitosamente!`n" -ForegroundColor Green
        
        Write-Host "📤 Próximos pasos para subir a GitHub:`n" -ForegroundColor Cyan
        Write-Host "   1. Crear repositorio en GitHub:" -ForegroundColor White
        Write-Host "      https://github.com/new`n" -ForegroundColor Gray
        
        Write-Host "   2. Conectar este repo con GitHub:" -ForegroundColor White
        Write-Host "      git remote add origin https://github.com/TU_USUARIO/projectj-brands-microservice.git`n" -ForegroundColor Gray
        
        Write-Host "   3. Hacer push:" -ForegroundColor White
        Write-Host "      git push -u origin master`n" -ForegroundColor Gray
        
        Write-Host "   O si ya existe el remote:" -ForegroundColor White
        Write-Host "      git push origin master`n" -ForegroundColor Gray
        
        Write-Host "📖 Ver guía completa en: GIT_GUIDE.md`n" -ForegroundColor Yellow
    } else {
        Write-Host "`n❌ Error al hacer commit`n" -ForegroundColor Red
    }
} else {
    Write-Host "`n❌ Commit cancelado`n" -ForegroundColor Red
}
