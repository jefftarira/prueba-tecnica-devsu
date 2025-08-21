# Prueba técnica - DEVSU - Jefferson Tarira

## 📋 Tabla de Contenidos

- [Tecnologías](#-tecnologías)
- [Arquitectura](#-arquitectura)
- [Prerrequisitos](#-prerrequisitos)
- [Estructura](#-estructura-del-proyecto)
- [Ejecución](#-ejecución)
- [Testing](#-testing)
- [API Endpoints](#-api-endpoints)

## 🛠 Tecnologías

| Tecnología | Versión |
|------------|---------|
| **Java** | Amazon Corretto 24 |
| **Spring Boot** | 3.5.4 |
| **PostgreSQL** | 17.6 |
| **Maven** | 3.9

### Dependencias Principales
- Spring Boot Starter Web
- Spring Boot Starter Data JPA
- Spring Boot Starter Validation
- Spring Boot Starter Test
- WebClient (Spring WebFlux)
- Testcontainers
- AssertJ

## 🏗 Arquitectura

```
┌─────────────────┐    HTTP    ┌──────────────────────┐
│  Cliente Web    │ ---------> │   Cliente Service   │
│   (Port 8081)   │            │    (Port 8081)      │
└─────────────────┘            └──────────────────────┘
                                         │
                                         │ PostgreSQL
                                         ▼
                               ┌──────────────────────┐
                               │  postgres-cliente    │
                               │    (Port 5432)      │
                               └──────────────────────┘

┌─────────────────┐    HTTP    ┌──────────────────────┐
│ Cuenta/Movim.   │ ---------> │Cuenta-Movim Service │
│   Web UI        │            │    (Port 8082)      │
└─────────────────┘            └──────────────────────┘
                                         │
                                         │ PostgreSQL
                                         ▼
                               ┌──────────────────────┐
                               │  postgres-cuenta     │
                               │    (Port 5433)      │
                               └──────────────────────┘
```

### Microservicios

1. **Cliente Service** (Puerto 8081)
    - Gestión de clientes y personas
    - CRUD completo de clientes
    - Validaciones de negocio

2. **Cuenta-Movimientos Service** (Puerto 8082)
    - Gestión de cuentas bancarias
    - Registro de movimientos
    - Generación de reportes
    - Comunicación HTTP con Cliente Service

## 📋 Prerrequisitos

- **Java 24** (Amazon Corretto recomendado)
- **Maven 3.9+**
- **Docker & Docker Compose**
- **Git**

## 🚀 Estructura del proyecto
```
prueba-devsu/
├── README.md
├── docker-compose.yml
├── cliente-service/
│   ├── Dockerfile
│   ├── pom.xml
│   └── src/
└── cuenta-movimientos-service/
    ├── Dockerfile
    ├── pom.xml
    └── src/
```

## ▶️ Ejecución

### Opción 1: Despliegue con Docker (Recomendado)

#### 🐳 Levantar todos los servicios
```bash
# Construir y levantar contenedores
docker-compose up -d --build

# Ver logs en tiempo real
docker-compose logs -f

# Ver estado de servicios
docker-compose ps
```

#### 🔍 Verificar que los servicios están funcionando
```bash
# Health checks
curl http://localhost:8081/actuator/health
curl http://localhost:8082/actuator/health

# Estado de bases de datos
docker-compose exec postgres-cliente pg_isready -U postgres
docker-compose exec postgres-cuenta pg_isready -U postgres
```

## 🧪 Testing

### Pruebas Unitarias y de Integración
```bash
# Ejecutar todas las pruebas
mvn clean test
```

## 📡 API Endpoints

### Cliente Service (Puerto 8081)

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/clientes` | Listar todos los clientes |
| GET | `/api/clientes/{id}` | Obtener cliente por ID |
| POST | `/api/clientes` | Crear nuevo cliente |
| PUT | `/api/clientes/{id}` | Actualizar cliente |
| DELETE | `/api/clientes/{id}` | Eliminar cliente |

### Cuenta-Movimientos Service (Puerto 8082)

| Método | Endpoint                   | Descripción                              |
|--------|----------------------------|------------------------------------------|
| GET | `/api/cuentas`             | Listar todas las cuentas                 |
| GET | `/api/cuentas/{id}`        | Obtener cuenta por ID                    |
| POST | `/api/cuentas`             | Crear nueva cuenta                       |
| PUT | `/api/cuentas/{id}`        | Actualizar cuenta                        |
| GET | `/api/movimientos/{id}`    | Obtener movimiento por ID                |
| POST | `/api/movimientos`         | Registrar movimiento                     |
| GET | `/api/movimientos/reporte?fechaInicio={fecha}&fechaFin={fecha}&cliente={id}` | Generar reporte de movimientos por fecha |


### Variables de Entorno

| Variable | Descripción | Valor por Defecto |
|----------|-------------|-------------------|
| `SPRING_PROFILES_ACTIVE` | Perfil de Spring | `docker` |
| `SPRING_JPA_SHOW_SQL` | Mostrar SQL | `true` |
| `MICROSERVICES_CLIENTE_URL` | URL Cliente Service | `http://cliente-service:8081` |

**Desarrollado por Jefferson Tarira**