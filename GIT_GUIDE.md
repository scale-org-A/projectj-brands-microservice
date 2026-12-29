# 📦 Guía de Git - Brands Microservice

Este documento contiene instrucciones para inicializar y subir el repositorio de Brands Microservice a GitHub/GitLab/Bitbucket.

---

## 🚀 Primera Vez - Configurar Git y Subir Repo

### 1. Verificar Estado Actual

```bash
cd c:\Proyectos\projectj-brands-microservice

# Ver estado del repositorio
git status

# Ver archivos que Git está viendo
git ls-files
```

### 2. Configurar Usuario Git (si no está configurado)

```bash
# Global (para todos los repos)
git config --global user.name "Tu Nombre"
git config --global user.email "tu.email@ejemplo.com"

# Solo para este repo
git config user.name "Tu Nombre"
git config user.email "tu.email@ejemplo.com"
```

### 3. Agregar Archivos al Staging Area

```bash
# Ver qué archivos están sin trackear
git status

# Agregar todos los archivos (respetando .gitignore)
git add .

# O agregar archivos específicos
git add pom.xml
git add src/
git add Dockerfile
git add docker-compose.yml
git add README.md

# Ver qué se va a commitear
git status
```

### 4. Hacer el Primer Commit

```bash
# Commit inicial con todos los archivos
git commit -m "Initial commit: Brands microservice with hexagonal architecture and JWT security"

# O commit más detallado
git commit -m "feat: Initial implementation of Brands microservice

- Hexagonal architecture (Domain, Application, Infrastructure, API)
- JWT authentication (validates tokens from monolith)
- Spring Boot 3.5.3 with Java 21
- MySQL database with JPA
- Docker support with multi-stage build
- Swagger UI with Bearer Auth
- MapStruct for object mapping
- Health checks with Actuator"
```

### 5. Crear Repositorio en GitHub/GitLab/Bitbucket

#### Opción A: GitHub
1. Ir a https://github.com/new
2. Nombre: `projectj-brands-microservice`
3. Descripción: `Brands microservice with hexagonal architecture and JWT security`
4. **NO marcar** "Initialize with README" (ya tienes uno)
5. Click "Create repository"

#### Opción B: GitLab
1. Ir a https://gitlab.com/projects/new
2. Project name: `projectj-brands-microservice`
3. Visibility: Private o Public
4. **NO marcar** "Initialize with README"
5. Click "Create project"

#### Opción C: Bitbucket
1. Ir a https://bitbucket.org/repo/create
2. Project name: `projectj-brands-microservice`
3. **NO marcar** "Include a README"
4. Click "Create repository"

### 6. Conectar Repo Local con Remoto

```bash
# Agregar el remote (cambiar URL por la de tu repo)
git remote add origin https://github.com/TU_USUARIO/projectj-brands-microservice.git

# O si usas SSH
git remote add origin git@github.com:TU_USUARIO/projectj-brands-microservice.git

# Verificar que se agregó correctamente
git remote -v
```

### 7. Subir el Código al Repositorio Remoto

```bash
# Primera vez - crear branch main y hacer push
git branch -M main
git push -u origin main

# O si el repo remoto está en 'master'
git branch -M master
git push -u origin master
```

### 8. Verificar en GitHub/GitLab

Ir a la URL del repositorio y verificar que todos los archivos estén subidos correctamente.

---

## 🔄 Workflow Diario - Commits y Push

### Hacer Cambios y Subirlos

```bash
# 1. Ver qué archivos cambiaron
git status

# 2. Ver diferencias específicas
git diff                    # Ver todos los cambios
git diff src/main/java/...  # Ver cambios en archivo específico

# 3. Agregar cambios al staging
git add .                   # Agregar todos los cambios
git add src/main/java/...   # Agregar archivo específico

# 4. Commit con mensaje descriptivo
git commit -m "fix: Corregir validación de nombres de marca"

# 5. Push al remoto
git push
```

### Mensajes de Commit Convencionales (Conventional Commits)

```bash
# Features nuevas
git commit -m "feat: Agregar endpoint para activar/desactivar marcas"

# Corrección de bugs
git commit -m "fix: Corregir error al eliminar marca inexistente"

# Cambios en documentación
git commit -m "docs: Actualizar README con instrucciones de Docker"

# Refactoring sin cambiar funcionalidad
git commit -m "refactor: Simplificar mapper de BrandApiMapper"

# Tests
git commit -m "test: Agregar tests unitarios para BrandService"

# Configuración/Build
git commit -m "chore: Actualizar dependencias de Spring Boot a 3.5.4"

# Mejora de performance
git commit -m "perf: Optimizar query de paginación de marcas"
```

---

## 🌿 Trabajo con Branches

### Crear Feature Branch

```bash
# Crear y cambiar a nueva rama
git checkout -b feature/agregar-filtros-busqueda

# O en dos pasos
git branch feature/agregar-filtros-busqueda
git checkout feature/agregar-filtros-busqueda

# Listar todas las ramas
git branch -a
```

### Hacer Cambios en el Branch

```bash
# Trabajar normalmente
git add .
git commit -m "feat: Agregar filtro por nombre en búsqueda de marcas"

# Push del branch al remoto
git push -u origin feature/agregar-filtros-busqueda
```

### Merge de Feature Branch a Main

```bash
# 1. Volver a main
git checkout main

# 2. Actualizar main con cambios remotos
git pull origin main

# 3. Mergear el feature branch
git merge feature/agregar-filtros-busqueda

# 4. Push de main actualizado
git push origin main

# 5. Eliminar el feature branch (opcional)
git branch -d feature/agregar-filtros-busqueda           # Local
git push origin --delete feature/agregar-filtros-busqueda # Remoto
```

---

## 🔍 Comandos Útiles

### Ver Historial

```bash
# Log completo
git log

# Log compacto (una línea por commit)
git log --oneline

# Log con gráfico de branches
git log --graph --oneline --all

# Ver últimos 5 commits
git log -5
```

### Deshacer Cambios

```bash
# Descartar cambios NO commiteados en un archivo
git checkout -- src/main/java/com/projectj/brands/api/controller/BrandController.java

# Descartar TODOS los cambios no commiteados
git checkout .

# Quitar archivo del staging (pero mantener cambios)
git reset HEAD src/main/java/...

# Deshacer último commit (manteniendo cambios)
git reset --soft HEAD~1

# Deshacer último commit (ELIMINANDO cambios - ⚠️ CUIDADO)
git reset --hard HEAD~1
```

### Sincronizar con Remoto

```bash
# Bajar cambios del remoto (sin hacer merge)
git fetch origin

# Bajar y mergear cambios del remoto
git pull origin main

# Ver diferencias entre local y remoto
git diff main origin/main
```

### Tags (Versiones)

```bash
# Crear tag para release
git tag -a v0.0.1 -m "Primera versión estable - JWT y Docker"

# Push de tags al remoto
git push origin v0.0.1

# Push de todos los tags
git push origin --tags

# Listar tags
git tag -l
```

---

## 🛡️ Buenas Prácticas

### ✅ Hacer

- ✅ Commits pequeños y frecuentes
- ✅ Mensajes de commit descriptivos
- ✅ Pull antes de push (evitar conflictos)
- ✅ Usar branches para features nuevas
- ✅ Revisar `git status` antes de commit
- ✅ Revisar `git diff` antes de commit
- ✅ Mantener .gitignore actualizado

### ❌ Evitar

- ❌ Commits gigantes con muchos cambios
- ❌ Mensajes de commit vagos ("fix", "update")
- ❌ Commitear archivos generados (target/, *.class)
- ❌ Commitear credenciales o secretos
- ❌ Force push a main (`git push -f`)
- ❌ Trabajar directamente en main (usar branches)

---

## 🆘 Solución de Problemas

### "fatal: not a git repository"

```bash
# Inicializar git en el directorio
git init
```

### "error: failed to push some refs"

```bash
# Hacer pull antes de push
git pull origin main --rebase
git push origin main
```

### "Your branch is behind 'origin/main'"

```bash
# Actualizar tu rama local
git pull origin main
```

### Olvidé agregar un archivo al último commit

```bash
# Agregar archivo olvidado
git add archivo-olvidado.java

# Modificar el último commit
git commit --amend --no-edit

# Force push (solo si NO has pusheado aún)
git push -f origin main  # ⚠️ CUIDADO
```

### Commitee credenciales por error

```bash
# Eliminar archivo del último commit
git rm --cached application.properties
git commit --amend -m "Remove credentials from config"

# Si ya hiciste push, cambiar las credenciales INMEDIATAMENTE
```

---

## 📊 Git Flow Recomendado

```
main (producción, siempre estable)
  ↓
develop (desarrollo, integración continua)
  ↓
feature/nueva-funcionalidad (ramas de features)
hotfix/correccion-urgente (correcciones urgentes)
```

### Setup de Git Flow

```bash
# 1. Crear branch de desarrollo
git checkout -b develop
git push -u origin develop

# 2. Para cada feature
git checkout develop
git checkout -b feature/nombre-feature
# ... trabajar ...
git checkout develop
git merge feature/nombre-feature
git push origin develop

# 3. Release a producción
git checkout main
git merge develop
git tag -a v1.0.0 -m "Release 1.0.0"
git push origin main --tags
```

---

## 🔗 Enlaces Útiles

- [Git Documentation](https://git-scm.com/doc)
- [GitHub Guides](https://guides.github.com/)
- [Conventional Commits](https://www.conventionalcommits.org/)
- [Git Flow Cheatsheet](https://danielkummer.github.io/git-flow-cheatsheet/)
- [Oh Shit, Git!?!](https://ohshitgit.com/) - Guía para arreglar errores comunes

---

## 📝 Plantilla .gitignore (ya incluida en el proyecto)

El archivo `.gitignore` ya está configurado para excluir:
- `target/` - Archivos compilados de Maven
- `.idea/`, `.vscode/` - Archivos de IDEs
- `*.log` - Logs
- `.env` - Variables de entorno
- `*.iml`, `*.ipr` - Archivos de IntelliJ
- Otros archivos temporales y generados

---

**Recuerda**: Nunca commitear:
- 🔑 Credenciales (passwords, API keys, tokens)
- 📦 Archivos compilados (`target/`, `*.jar`)
- 🗃️ Bases de datos locales
- 🔧 Configuraciones de IDE específicas del usuario
