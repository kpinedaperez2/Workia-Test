# Pedido Microservice

**Descripción breve**  
Microservicio REST para la **gestión de pedidos** (creación). Recibe un pedido en JSON, valida, calcula subtotales y total (usar `BigDecimal`), asigna fecha de creación y persiste. Implementado con una arquitectura hexagonal/ports-and-adapters ligera y buenas prácticas (DTO / Model / Entity, MapStruct, validación, manejo global de excepciones).

---

## Tecnologías
- Java 17
- Spring Boot (Web, Data JPA, Validation)
- Gradle
- H2 (embedded; `file:` mode para persistencia en demo)
- MapStruct (DTO ↔ Model ↔ Entity mapping)
- Lombok (reduce boilerplate)
- JUnit 5 + Mockito (tests)
- Logging con SLF4J / Logback
- Optional: Dockerfile para empaquetado

---

## Estructura del proyecto (paquetes principales)
```
workia-test/                          # Root project
├── build.gradle                      # Gradle build file
├── src
│   ├── main
│   │   ├── java/com/local/workia
│   │   │   ├── application           # Casos de uso (servicios de aplicación)
│   │   │   ├── domain                # Modelos de negocio y puertos
│   │   │   ├── infrastructure        # Adaptadores de persistencia, mapeadores
│   │   │   └── router                # Controladores REST
│   │   └── resources
│   │       └── application.yml       # Configuración de Spring Boot
│   └── test/java/com/local/workia    # Tests unitarios e integración
```

---

## API

### POST `/api/pedidos`
Crea un pedido.

**Request JSON (ejemplo happy path)**:
```json
{
  "nombre": "Test Test",
  "email": "test@example.com",
  "productos": [
    {
      "nombre": "producto A",
      "cantidad": 2,
      "precioUnitario": 19.99
    },
    {
      "nombre": "producto B",
      "cantidad": 1,
      "precioUnitario": 39.50
    }
  ]
}
```

**Response JSON (201 Created, ejemplo happy path)**:
```json
{
  "id": 1,
  "nombre": "Test Test",
  "email": "test@example.com",
  "productos": [
    {"nombre":"producto A","cantidad":2,"precioUnitario":19.99,"subtotal":39.98},
    {"nombre":"producto B","cantidad":1,"precioUnitario":39.50,"subtotal":39.50}
  ],
  "total": 79.48,
  "fechaCreacion": "2025-09-14T21:00:00"
}
```

**Validaciones principales**
- `nombre`: no vacío
- `email`: formato válido --> ***aaaaaaa@undominio.alg***
- `productos`: no vacío
- `producto.cantidad > 0`
- `producto.precioUnitario >= 0`

- ***!!!Los casos de prueba para cada posible error se incluyen en una collection de postman apta para su importacion.!!!***
---

## Cómo ejecutar (local)

Requisitos: JDK 17, Gradle (o `./gradlew` incluido)

1. Compilar:
```bash
./gradlew clean build
```

2. Ejecutar:
```bash
./gradlew bootRun
# o
java -jar build/libs/<artifact>.jar
```

3. H2 Console: `http://localhost:8080/h2-console`  
   JDBC URL por defecto (en `application.yml`): `jdbc:h2:file:./data/pedidosdb`

---

## Comandos útiles / pruebas
- Crear pedido (curl):
```bash
curl -X POST http://localhost:8080/api/pedidos  -H "Content-Type: application/json"  -d @pedido.json
```

- Tests:
```bash
./gradlew test
```

---

## Configuración importante (`application.yml`)
- H2 en modo `file:` para persistencia entre reinicios (útil en demos).
- `spring.jpa.hibernate.ddl-auto=update` (solo para demo/dev; en prod usar migraciones con Flyway/Liquibase).
- Logging configurable via `logging.level`.

---

## Mapeos y separación de capas
- **DTO**: entrada/salida (controller).
- **Model**: representación de negocio (service).
- **Entity**: persistencia (JPA).
- MapStruct se usa para transformar entre las tres capas (DTO ↔ Model ↔ Entity).
- Repositorio JPA (Spring Data) sólo usado dentro del adapter de persistencia (implementación del puerto).

---

## Tests
- Unit tests con JUnit5 + Mockito.
- Integration tests con `@SpringBootTest` + `MockMvc`.
- Para tests de integración más reales se recomienda usar **Testcontainers** (Postgres/CockroachDB) en CI.

---

## 🐳 Build & Run con Docker

El proyecto incluye un `Dockerfile` y un `docker-compose.yml` que permiten levantar la aplicación fácilmente en un contenedor.

### 1. Construir la imagen
```bash
docker build -t workia-test:latest .
```

### 2. Ejecutar con Docker Compose
```bash
docker-compose up -d
```

### 3. Ver logs
```bash
docker logs -f workia-test
```

### 4. Detener y eliminar contenedor
```bash
docker-compose down
```

---

# Decisiones de diseño, arquitectura e impacto

### Arquitectura hexagonal (ports & adapters)
- Aísla dominio de infraestructura, facilita testing y reemplazo de adaptadores.
- Mejora mantenibilidad y escalabilidad.

### Separación DTO ↔ Model ↔ Entity
- Claridad de responsabilidades.
- Facilidad de testeo y evolución independiente de API / dominio / persistencia.

### Uso de MapStruct
- Evita boilerplate y errores en mapeos.
- Genera código eficiente en tiempo de compilación.

### Persistencia con JPA/H2
- H2 para demo rápida; reemplazable por Postgres en producción.
- `BigDecimal` para precisión monetaria.

### Manejo de errores global
- Respuestas consistentes y claras a clientes.

### Extras
- Se incluyeron 2 imagenes correspondientes al diagrama generico de arquitectura y al diagrama de secuencia correspondiente, ambos generados con PlantUml.

---

# Mejoras futuras posibles

- DB real (Postgres) con configuraciones de pool (HikariCP).
- Cache distribuido (Redis) para lecturas frecuentes.
- Mensajería (Kafka/RabbitMQ) para desacoplar procesos pesados.
- Idempotencia en operaciones (cabecera Idempotency-Key).
- Observabilidad (Prometheus, Grafana, OpenTelemetry).

---
## 🤝 Contribuciones
1. Fork al repo
2. Crea tu branch (`git checkout -b feature/xyz`)
3. Commit a los cambios (`git commit -m "Add xyz"`)
4. Pushear la branch (`git push origin feature/xyz`)
5. Abrir un Pull Request

---
