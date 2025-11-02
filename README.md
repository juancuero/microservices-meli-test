# 🧩 Juan Cuero — Microservicio de Comparación de Productos

Este proyecto forma parte de la prueba de desarrollador Backend para la empresa  **MercadoLibre**, diseñado para manejar productos, atributos y calificaciones de manera distribuida.  
Implementa una arquitectura **modular y escalable** basada en microservicios, patrones de diseño sólidos y componentes asincrónicos optimizados para alto rendimiento.

---

## 🚀 Tecnologías Principales

| Capa | Tecnología | Descripción |
|------|-------------|-------------|
| **Backend Core** | Java , Kotlin, Go | Lenguajes principales del ecosistema. |
| **Framework Web (Java/Kotlin)** | Spring Boot 3.5 | Framework base para el desarrollo REST en Java/Kotlin. |
| **Framework Web (Go)** | Gin | Framework ligero y de alto rendimiento para servicios REST en Go. |
| **Persistencia** | PostgreSQL, MongoDB | Bases de datos principales: relacional y documental. |
| **ORM / DB Layer** | Spring Data JPA, Spring Data MongoDB | Mapeo objeto-relacional y mapeo documental para repositorios. |
| **Mensajería y Caching** | Redis, Kafka | Redis para cacheo y colas ligeras; Kafka para mensajería distribuida y eventos. |
| **Contenedores** | Docker & Docker Compose | Orquestación local de microservicios y dependencias. |
| **Testing** | JUnit 5 + Mockito + Testcontainers | Pruebas unitarias, de integración y contenedores reproducibles. |
| **Cliente REST** | Spring Cloud OpenFeign | Comunicación entre microservicios mediante interfaces declarativas. |
| **Control de versiones** | Git + GitHub | Repositorio, control de cambios y gestión de ramas. |

---

## 🧱 Arquitectura General

El sistema se divide en tres microservicios:

### 1️⃣ `ms-products`
- Gestiona la información principal del producto.
- Expone el endpoint `/products/compare` que:
  - Obtiene productos desde base de datos.
  - Consulta especificaciones vía Feign a `ms-product-attributes`.
  - Consulta promedios de calificación vía Feign a `ms-product-ratings`.
  - Combina toda la información en un solo DTO (`ProductWithSpecifications`).

### 2️⃣ `ms-product-attributes`
- Responsable de administrar los atributos o especificaciones de productos.
- Persistencia basada en MongoDB.
- Endpoints batch para obtener atributos de múltiples productos.
- Incluye repositorios Mongo (`SpringProductAttributeValueMongoRepository`).

### 3️⃣ `ms-product-ratings`
- Maneja las calificaciones (ratings) de los productos.
- Persistencia principal: PostgreSQL.
- Cache en Redis con actualizaciones incrementales y worker asíncrono para recalcular promedios.
- Expone:
  - `POST /ratings` → Crear calificación.
  - `GET /ratings/:productUUID` → Consultar promedio.
  - `POST /ratings/bulk` → Obtener promedios por lote.

---

## 🧩 Patrones y Principios Utilizados

| Categoría | Patrón / Principio | Descripción |
|------------|--------------------|--------------|
| **Arquitectura** | Clean Architecture / Hexagonal | Separación entre dominio, aplicación e infraestructura. |
| **Integración** | API Composition | Unifica datos de múltiples microservicios (productos + atributos + ratings). |
| **Resiliencia** | Circuit Breaker & Fallback (Feign) | Manejo de errores tolerante entre servicios REST. |
| **Asincronía** | Worker Queue con Go + Redis | Recalculo asíncrono de promedios sin bloquear requests. |
| **Diseño** | Inyección de Dependencias | Todos los componentes son inyectados vía constructor. |
| **POO / SOLID** | SRP, DIP, OCP | Clases con responsabilidades únicas, desacopladas del framework. |
| **Testing** | Mock Objects y Testcontainers | Pruebas unitarias e integración real con PostgreSQL. |

---

## 🤖 Uso de IA en el Desarrollo

El desarrollo fue asistido mediante ChatGPT (GPT-5) para:
- Refactorizar estructuras de repositorios y servicios.
- Generar controladores REST y contratos Feign consistentes.
- Optimizar flujos asincrónicos (Redis + Go Worker Pattern).
- Documentar patrones y procesos complejos en lenguaje natural.
- Acelerar la redacción de test unitarios, mocks y configuraciones Docker.

La IA no reemplazó la lógica de negocio; fue utilizada como *pair programming assistant* para acelerar tareas repetitivas y mejorar la legibilidad del código.

---

## 🧪 Testing

### Unit Tests
- `JUnit5` + `Mockito` para pruebas de lógica y controladores.
- Ejemplo:
  - `CompareProductsControllerTest`
  - `ProductAttributeValueMongoRepositoryImplTest`

### Integration Tests
- `Testcontainers` para PostgreSQL, Redis y MongoDB.
- Tests reproducibles sin dependencias locales.

### Comando:
```bash
mvn test
```

o para un test específico:
```bash
mvn -Dtest=CompareProductsControllerTest test
```

---

## ⚙️ Docker y Compose

Cada microservicio incluye su `Dockerfile` y un `docker-compose.yml` con los servicios necesarios:

```bash
docker compose up --build
```

Servicios disponibles:

| Servicio | Puerto | Descripción |
|-----------|---------|--------------|
| `ms-products` | `8081` | API principal |
| `ms-product-attributes` | `8082` | Atributos y especificaciones |
| `ms-product-ratings` | `8083` | Calificaciones y Redis cache |
| `postgres` | `5432` | Base de datos principal |
| `redis` | `6379` | Cache in-memory |

---

## 📡 Endpoints principales

### `ms-products`
| Método | Endpoint | Descripción |
|--------|-----------|-------------|
| `POST` | `/products/compare` | Retorna información combinada de productos, atributos y ratings. |

### `ms-product-attributes`
| Método | Endpoint | Descripción |
|--------|-----------|-------------|
| `POST` | `/product-attributes/batch` | Retorna especificaciones por lista de UUIDs. |

### `ms-product-ratings`
| Método | Endpoint | Descripción |
|--------|-----------|-------------|
| `POST` | `/ratings` | Crea una nueva calificación. |
| `GET` | `/ratings/{productUUID}` | Retorna promedio del producto. |
| `POST` | `/ratings/bulk` | Retorna promedios de varios productos. |

---

## 🧠 Ejemplo de flujo de comparación

1. Cliente envía:
```json
{
  "uuids": [
    "5a41a546-52f3-4a5a-b2b0-06accc3b36f1",
    "d31c84a2-00df-4a09-bcb1-43d91ff7d6aa"
  ]
}
```

2. `ms-products`:
   - Consulta DB → productos.
   - Consulta `ms-product-attributes` → especificaciones.
   - Consulta `ms-product-ratings` → calificaciones promedio.
   - Devuelve todo unificado.

3. Respuesta:
```json
[
  {
    "uuid": "5a41a546-52f3-4a5a-b2b0-06accc3b36f1",
    "name": "Laptop HP",
    "price": 4500.0,
    "specifications": [
      { "name": "RAM", "value": "16GB" },
      { "name": "CPU", "value": "Intel i7" }
    ],
    "rating": 4.5
  }
]
```

---
 

## 📬 Ejemplos de uso en Postman

En esta sección se documentan las pruebas realizadas en **Postman** para verificar el funcionamiento de los endpoints principales de los microservicios.

# 🧩 API Workflow — Comparación de Productos

## 1️⃣ Crear Categoría  
Se crea la categoría **Hogar y Decoración** para agrupar productos de iluminación y mobiliario.  
![Crear categoría](screens/1-crear-categoria.png)

---

## 2️⃣ Crear Atributos  
Creamos los atributos que pertenecen a la categoría:  
- **Material** (select con valores predefinidos)  
- **Potencia (W)** (número)  
![Crear atributos 1](screens/2-crear-atributos-1.png)  
![Crear atributos 2](screens/2-crear-atributos-2.png)

---

## 3️⃣ Asociar Atributos a la Categoría  
Actualizamos la categoría para vincular los atributos creados.  
![Actualizar categoría con atributos](screens/3-actualizamos-categoria-atributos.png)

---

## 4️⃣ Crear Productos  
Creamos los productos dentro de la categoría:  
- 🪔 *Lámpara de Mesa Moderna Aurora*  
- 💡 *Lámpara Industrial Orion*  
![Producto 1 creado](screens/4-producto-1-creado.png)  
![Producto 2 creado](screens/4-producto-2-creado.png)

---

## 5️⃣ Comparar Productos  
Usamos el endpoint `/api/products/compare` para comparar ambos productos y ver sus especificaciones lado a lado.  
![Comparar productos](screens/5-comparamos-productos.png)

---

## 6️⃣ Calificar Productos  
Se agregan calificaciones y comentarios a los productos mediante `/api/ratings`.  
![Agregar calificación](screens/6-agregamos-estrellas.png)  
![Agregar calificación 2](screens/6-agregamos-estrellas-2.png)  
![Agregar calificación 3](screens/6-agregamos-estrellas-3.png)

---

## 7️⃣ Comparar de Nuevo con Rating Promedio  
Visualizamos nuevamente los productos con su promedio de calificaciones actualizado.  
![Comparar de nuevo](screens/7-comparamos-de-nuevo.png)

### 🧾 Respuesta JSON de la Comparación

Este es el **JSON de respuesta completo** del endpoint `/api/products/compare`, que muestra los productos comparados con sus especificaciones y calificación promedio (en el pantallazo no alcanzaba a verse completo):

```json
[
  {
    "uuid": "da85821e-80e9-480b-b541-8fcd3bb9696f",
    "name": "Lámpara de Mesa Moderna Aurora",
    "description": "Lámpara de mesa con base de madera natural y pantalla de lino, estilo escandinavo.",
    "price": 79.99,
    "specifications": [
      {
        "name": "Material",
        "value": "Madera"
      },
      {
        "name": "Potencia (W)",
        "value": "12"
      }
    ],
    "rating": 3.5
  },
  {
    "uuid": "8034ed87-9463-4e9e-aa1f-7b0b911e122f",
    "name": "Lámpara Industrial Orion",
    "description": "Lámpara metálica con acabado negro mate y bombillo LED de bajo consumo.",
    "price": 84.5,
    "specifications": [
      {
        "name": "Material",
        "value": "Metal"
      },
      {
        "name": "Potencia (W)",
        "value": "15"
      }
    ],
    "rating": 5.0
  }
]
```

### 🧩 Faltantes y Mejoras Pendientes

Durante el desarrollo del proyecto quedaron algunos puntos por implementar o refinar que se consideran como **próximos pasos** para completar la arquitectura y las buenas prácticas del ecosistema de microservicios:

- 🖼️ **Microservicio de Media (ms-media)**:  
  Falta crear el servicio encargado de gestionar y almacenar las imágenes de los productos (subida, procesamiento, y entrega optimizada).  

- 🔄 **Implementación del Patrón Saga**:  
  No se alcanzó a integrar la coordinación de transacciones distribuidas entre microservicios, algo que se planeaba aplicar con un orquestador o coreografía usando Kafka.  

- 🧪 **Pruebas y Cobertura (Testing & Coverage)**:  
  Aún faltan pruebas unitarias e integrales para alcanzar un nivel adecuado de cobertura, especialmente en controladores y servicios críticos.  

- 🧰 **Integración con SonarQube**:  
  No se incluyó la configuración de análisis estático de código ni las reglas de calidad y seguridad automatizadas.  

- ⚙️ **Migraciones con Flyway**:  
  Quedó pendiente incorporar el control de versiones de base de datos mediante Flyway, para estandarizar los esquemas de PostgreSQL.  

- ✅ **Validaciones adicionales**:  
  Algunos endpoints podrían reforzarse con validaciones de negocio y formatos más estrictos (por ejemplo, manejo de errores centralizado y DTOs validados).  

- 🚀 **Demostración de Conocimientos**:  
  A través de este proyecto se buscó reflejar la experiencia con **Java** y **Kotlin**, junto con los nuevos aprendizajes en **Go (Golang)** y su ecosistema (Gin, Redis, PostgreSQL).  

---

📦 **Repositorio Juan Cuero:**  
🔗 [https://github.com/juancuero](https://github.com/juancuero)
