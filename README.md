# ExcelTask - Task Management API

## Descripción

ExcelTask es una API REST desarrollada con Spring Boot para la gestión de tareas. Permite crear, consultar, actualizar y eliminar tareas con diferentes estados, fechas de vencimiento y descripciones detalladas.

## Características

- ✅ **CRUD completo** de tareas
- 📅 **Gestión de fechas de vencimiento**
- 🏷️ **Estados de tareas** (PENDING, IN_PROGRESS, DONE)
- 🔍 **Filtrado por estado**
- ✍️ **Validación de datos** con Bean Validation
- 🗄️ **Persistencia en base de datos** H2 (en memoria)
- 🔒 **Transacciones** para garantizar consistencia de datos
- 📊 **Auditoría automática** de fechas de creación y modificación
- 🛡️ **Manejo global de excepciones**

## Tecnologías

- **Java 17**
- **Spring Boot 3.5.7**
- **Spring Data JPA**
- **H2 Database** (in-memory)
- **Bean Validation**
- **Maven**

## Requisitos Previos

- Java 17 o superior
- Maven 3.6+ (o usar el wrapper incluido: `mvnw` / `mvnw.cmd`)

## Instalación y Ejecución

### Clonar el repositorio

```bash
git clone https://github.com/SebasianDev/ExcelCreditBackendSp.git
cd ExcelTask
```

### Ejecutar la aplicación

#### Opción 1: Usando Maven Wrapper

**Windows:**
```bash
./mvnw.cmd spring-boot:run
```

**Linux/Mac:**
```bash
./mvnw spring-boot:run
```

#### Opción 2: Usando Maven (si está instalado)

```bash
mvn spring-boot:run
```

#### Opción 3: Compilar y ejecutar el JAR

```bash
mvn clean package
java -jar target/ExcelTask-0.0.1-SNAPSHOT.jar
```

La aplicación estará disponible en: `http://localhost:8080`

## Configuración

La configuración de la aplicación se encuentra en `src/main/resources/application.properties`:

- **Base de datos**: H2 en memoria
- **Consola H2**: Disponible en `http://localhost:8080/h2-console`
  - JDBC URL: `jdbc:h2:mem:tasksdb`
  - Usuario: `sa`
  - Contraseña: (vacía)
- **JPA**: Modo `update` (actualiza el esquema automáticamente)

## API Endpoints

Base URL: `http://localhost:8080/api/v1/tasks`

### Crear una tarea

```http
POST /api/v1/tasks
Content-Type: application/json

{
  "title": "Completar documentación",
  "description": "Terminar el README del proyecto",
  "dueDate": "2024-12-31",
  "status": "PENDING"
}
```

**Respuesta (201 Created):**
```json
{
  "id": 1,
  "title": "Completar documentación",
  "description": "Terminar el README del proyecto",
  "dueDate": "2024-12-31",
  "status": "PENDING",
  "createdAt": "2024-12-01T10:30:00Z",
  "updatedAt": "2024-12-01T10:30:00Z"
}
```

### Obtener todas las tareas

```http
GET /api/v1/tasks
```


### Obtener una tarea por ID

```http
GET /api/v1/tasks/{id}
```

**Respuesta (200 OK):**
```json
{
  "id": 1,
  "title": "Completar documentación",
  "description": "Terminar el README del proyecto",
  "dueDate": "2024-12-31",
  "status": "PENDING",
  "createdAt": "2024-12-01T10:30:00Z",
  "updatedAt": "2024-12-01T10:30:00Z"
}
```

### Actualizar una tarea

```http
PUT /api/v1/tasks/{id}
Content-Type: application/json

{
  "title": "Completar documentación - Actualizado",
  "description": "Terminar el README del proyecto",
  "dueDate": "2024-12-31",
  "status": "IN_PROGRESS"
}
```

### Eliminar una tarea

```http
DELETE /api/v1/tasks/{id}
```

**Respuesta (204 No Content)**

## Estados de Tareas

Los estados disponibles son:

- `PENDING` - Tarea pendiente (por defecto)
- `IN_PROGRESS` - Tarea en progreso
- `DONE` - Tarea completada

## Validaciones

- **title**: Obligatorio, máximo 120 caracteres
- **description**: Opcional, máximo 2000 caracteres
- **dueDate**: Opcional, formato ISO (YYYY-MM-DD)
- **status**: Opcional, debe ser uno de los valores del enum TaskStatus

## Estructura del Proyecto

```
ExcelTask/
├── src/
│   ├── main/
│   │   ├── java/com/example/excelTask/
│   │   │   ├── config/
│   │   │   │   └── JpaConfig.java          # Configuración de JPA Auditing
│   │   │   ├── domain/
│   │   │   │   ├── Task.java               # Entidad principal
│   │   │   │   └── TaskStatus.java         # Enum de estados
│   │   │   ├── repository/
│   │   │   │   └── TaskRepository.java     # Repositorio JPA
│   │   │   ├── service/
│   │   │   │   ├── TaskService.java        # Interface del servicio
│   │   │   │   └── TaskServiceImpl.java    # Implementación del servicio
│   │   │   ├── web/
│   │   │   │   ├── dto/
│   │   │   │   │   ├── TaskRequest.java    # DTO de entrada
│   │   │   │   │   └── TaskResponse.java   # DTO de salida
│   │   │   │   ├── error/
│   │   │   │   │   └── GlobalExceptionHandler.java  # Manejo de excepciones
│   │   │   │   ├── mapper/
│   │   │   │   │   └── TaskMapper.java     # Mapper entre entidades y DTOs
│   │   │   │   └── TaskController.java     # Controlador REST
│   │   │   └── ExcelTaskApplication.java   # Clase principal
│   │   └── resources/
│   │       └── application.properties       # Configuración
│   └── test/
│       └── java/com/example/excelTask/
└── pom.xml                                   # Dependencias Maven
```

## Arquitectura

El proyecto sigue una **arquitectura en capas** con separación de responsabilidades:

1. **Capa de Presentación** (`web`): Controladores REST y DTOs
2. **Capa de Servicio** (`service`): Lógica de negocio
3. **Capa de Repositorio** (`repository`): Acceso a datos con JPA
4. **Capa de Dominio** (`domain`): Entidades y enums

### Patrones de Diseño Utilizados

- **DTO Pattern**: Separación entre entidades de dominio y objetos de transferencia
- **Repository Pattern**: Abstracción del acceso a datos
- **Service Pattern**: Encapsulación de la lógica de negocio
- **Mapper Pattern**: Conversión entre entidades y DTOs
- **Controller Advice**: Manejo centralizado de excepciones

## Testing

Ejecutar los tests:

```bash
mvn test
```

## Base de Datos

La aplicación utiliza **H2 Database** en modo memoria. Al reiniciar la aplicación, los datos se perderán. 

Para acceder a la consola de H2:
1. Ejecutar la aplicación
2. Navegar a: `http://localhost:8080/h2-console`
3. Usar la configuración:
   - JDBC URL: `jdbc:h2:mem:tasksdb`
   - Usuario: `sa`
   - Contraseña: (dejar vacío)

## Datos Iniciales

La aplicación carga automáticamente una tarea de ejemplo al iniciar:

```java
Task: "Primera Tarea"
Status: PENDING
```

## Notas Importantes

- La base de datos H2 es **en memoria**, por lo que los datos se pierden al reiniciar la aplicación
- Para producción, se recomienda cambiar a una base de datos persistente (PostgreSQL, MySQL, etc.)
- Las transacciones están habilitadas a nivel de servicio para garantizar consistencia
- La auditoría automática registra `createdAt` y `updatedAt` en todas las entidades


## Licencia

Este proyecto es de código abierto y está disponible para uso educativo.

## Contacto

Para preguntas o sugerencias, por favor abra un issue en el repositorio.

