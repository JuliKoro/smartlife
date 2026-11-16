# SmartLife (DDSI — UTN BA)

Implementación del caso práctico **SmartLife**. El alcance y las reglas de negocio del dominio siguen el enunciado oficial:

[**[DDSI UTN BA] SmartLife — Caso práctico** (Google Docs)](https://docs.google.com/document/d/1N7W2UuWuqmDRuR1pTH5QtjBoojgJwH9_ujmGvih9fmA/edit?tab=t.0#heading=h.9alaamq85m85)

El código de este repositorio está pensado para **respetar ese enunciado** (entidades, flujos y responsabilidades que allí se definen).

---

## Requisitos previos

- JDK 21
- Maven 3.9+
- Docker (opcional, solo para construir y ejecutar contenedores)

---

## Estructura del repositorio

```
smartlife/
├── pom.xml                 # POM padre: versiones y dependencyManagement
├── common-lib/             # Librería compartida (JAR), disponible en el reactor
└── sales-service/        # Servicio de ventas — puerto 8082 (ver application.yaml)
```

`common-lib` forma parte del reactor Maven; los builds Docker usan la raíz como contexto para resolver el POM padre y los módulos (`-pl sales-service -am`).

---

## Tecnologías

| Tecnología          | Versión       |
|---------------------|---------------|
| Java                | 21            |
| Spring Boot         | 4.0.5         |
| Spring Cloud BOM    | 2025.1.1      |
| Lombok              | 1.18.42       |
| Maven               | 3.9+          |

El BOM de Spring Cloud está declarado en el POM padre para que los módulos puedan incorporar dependencias de Spring Cloud sin fijar versión en cada uno.

---

## Desarrollo local (Maven)

Todos los comandos se ejecutan desde la **raíz del proyecto**.

### Compilar todos los módulos

```bash
mvn clean install
```

Esto construye `common-lib` y luego `sales-service` según el orden del reactor.

### Ejecutar el servicio de ventas

```bash
mvn spring-boot:run -pl sales-service
```

El puerto por defecto está definido en `sales-service/src/main/resources/application.yaml` (8082).

### Broker de eventos (RabbitMQ)

`sales-service` publica el evento `VentaRegistrada` en el exchange de tipo topic `eventos` (routing key `venta.registrada`). Por defecto el broker está deshabilitado y el evento solo se registra en el log, así el servicio y los tests corren sin RabbitMQ.

Para publicar en RabbitMQ:

```bash
docker compose up -d rabbitmq
```

```bash
SMARTLIFE_BROKER_ENABLED=true mvn spring-boot:run -pl sales-service
```

El panel de RabbitMQ queda en http://localhost:15672 (usuario `guest`, clave `guest`). Para ver los mensajes, crear una cola y vincularla al exchange `eventos` con la binding key `venta.#`.

---

## Construcción de imágenes Docker

El proyecto es multi-módulo Maven. **El contexto de construcción debe ser la raíz del repositorio**; si se limita a la carpeta del servicio, Maven no encontrará el POM padre ni el resto del reactor.

### Construcción manual (CLI)

Desde la raíz del proyecto, usando el Dockerfile del servicio con `-f` y contexto `.`:

```bash
docker build -t sales-service-img -f sales-service/Dockerfile .
```

### Ejecutar el contenedor

Ajustá el mapeo de puertos al que exponga la aplicación dentro del contenedor (en `application.yaml` está **8082**):

```bash
docker run -p 8082:8082 sales-service-img
```

### Nota sobre `ARG SERVICE_NAME`

El Dockerfile define `ARG SERVICE_NAME` (por defecto `sales-service`). Solo hace falta sobreescribirlo si reutilizás el mismo patrón de build para otro módulo:

```bash
docker build --build-arg SERVICE_NAME=otro-service -f otro-service/Dockerfile .
```

---

## Estado del proyecto

`sales-service` concentra el dominio de ventas alineado al enunciado SmartLife (comercio, productos, ventas, impuestos, observadores, etc.). `common-lib` está preparada para código compartido entre servicios a medida que el trabajo práctico lo requiera.
