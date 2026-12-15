# SIAU

SIAU es una API REST para consultar la configuración de encuestas de satisfacción asociadas a los servicios hospitalarios: servicios disponibles, tipos de encuesta vinculados y preguntas activas. El proyecto está construido con Java 21 y Spring Boot, usa Spring Data JPA para acceder a PostgreSQL y expone documentación interactiva con OpenAPI/Swagger.

> **Alcance actual:** la API implementa consultas `GET`. Aunque el modelo de datos incluye encuestas y respuestas, no hay endpoints para crear o guardar encuestas, registrar respuestas ni consultar las opciones de respuesta.

## Requisitos

- JDK 21.
- PostgreSQL accesible desde la aplicación.
- Gradle Wrapper incluido en el repositorio (`gradlew`/`gradlew.bat`); descarga Gradle 9.8.2 cuando sea necesario.

## Configuración

La configuración base está en `src/main/resources/application.yaml`:

| Propiedad | Valor base |
| --- | --- |
| URL JDBC | `jdbc:postgresql://localhost:5432/pruebas` |
| Usuario | `postgres` |
| Puerto HTTP | `8002` |
| Esquema JPA | `ddl-auto: update` |

Crea la base de datos `pruebas` (o configura otra URL) y proporciona las credenciales de PostgreSQL. Los valores del archivo se pueden sobrescribir con variables de entorno de Spring Boot; por ejemplo, en PowerShell:

```powershell
$env:SPRING_DATASOURCE_URL = "jdbc:postgresql://localhost:5432/pruebas"
$env:SPRING_DATASOURCE_USERNAME = "postgres"
$env:SPRING_DATASOURCE_PASSWORD = "<contraseña>"
$env:SERVER_PORT = "8002"
```

En macOS/Linux:

```sh
export SPRING_DATASOURCE_URL='jdbc:postgresql://localhost:5432/pruebas'
export SPRING_DATASOURCE_USERNAME='postgres'
export SPRING_DATASOURCE_PASSWORD='<contraseña>'
export SERVER_PORT='8002'
```

Usa credenciales propias para cada entorno; no guardes contraseñas reales en el repositorio. `ddl-auto: update` permite que Hibernate actualice el esquema al iniciar. Esto modifica la base de datos, por lo que conviene respaldarla y usar una estrategia de migraciones revisada antes de desplegar en producción.

## Ejecutar

Desde la raíz del proyecto, en PowerShell:

```powershell
.\gradlew.bat bootRun
```

En macOS/Linux:

```sh
./gradlew bootRun
```

La API escucha en `http://localhost:8002` con la configuración predeterminada. La interfaz Swagger está en `http://localhost:8002/swagger-ui.html` y el documento OpenAPI en `http://localhost:8002/v3/api-docs`.

## Cómo funciona

Las solicitudes pasan por estas capas:

1. Los controladores REST (`controllers`) reciben la ruta y delegan la operación.
2. Los servicios (`service` y `service/impl`) aplican las consultas y transforman entidades en DTO de respuesta mediante `ModelMapper`.
3. Los repositorios (`repository`) usan Spring Data JPA para consultar PostgreSQL.
4. Las entidades (`entity`) representan el dominio y su relación con las tablas.

El modelo contempla los servicios hospitalarios (`Servicio`), su asociación con tipos de encuesta (`ServicioEncuestaTipo` y `EncuestaTipo`), las preguntas y opciones de respuesta, y las encuestas con sus respuestas y observaciones. Ese modelo es más amplio que la API disponible actualmente: las opciones, encuestas y respuestas no tienen rutas REST implementadas.

## Endpoints disponibles

Todas las rutas devuelven listas JSON. Si no existen registros coincidentes, el resultado es una lista vacía.

| Método y ruta | Comportamiento | Campos principales |
| --- | --- | --- |
| `GET /servicio` | Lista servicios activos. | `id`, `nombre`, `descripcion`, `activo` |
| `GET /encuestaTipo/idServicio/{id}` | Lista tipos de encuesta asociados al servicio indicado. | `id`, `codigo`, `nombre`, `descripcion`, `activo`, `actualizadoEn` |
| `GET /preguntas/encuestaTipo/{id}` | Lista preguntas activas del tipo de encuesta indicado, ordenadas por `orden`. | `id`, `numero`, `codigo`, `enunciado`, `tipoRespuesta`, `obligatoria`, `requiereObservacionBaja`, `activa` |

Ejemplos de consulta:

```sh
curl http://localhost:8002/servicio
curl http://localhost:8002/encuestaTipo/idServicio/1
curl http://localhost:8002/preguntas/encuestaTipo/1
```

`tipoRespuesta` puede ser `ESCALA_1_5`, `SI_NO`, `OPCION_UNICA`, `ESCALA_1_10` o `TEXTO`. La consulta de tipos de encuesta filtra por la relación con el servicio, pero no aplica un filtro de activo en el repositorio; la consulta de preguntas sí filtra por activas.

## Datos de ejemplo

`src/main/resources/import.sql` contiene datos de ejemplo para un tipo de encuesta de satisfacción, preguntas, algunas opciones, un servicio y registros de encuesta/respuestas. No debe tratarse como una migración ni como un script idempotente: repetirlo puede duplicar registros o fallar por restricciones únicas. Además, las inserciones de respuestas usan `encuesta_id = 1`, por lo que presuponen que existe una encuesta con ese identificador.

No asumas que los datos se cargan automáticamente al iniciar. Antes de usar el script, revisa su contenido, confirma que el esquema ya existe, comprueba los identificadores y restricciones de la base destino y prepara un respaldo. No lo ejecutes sin adaptarlo y validarlo para un entorno de producción.

## Pruebas

Para ejecutar las pruebas:

```powershell
.\gradlew.bat test
```

```sh
./gradlew test
```

La prueba actual (`SiauApplicationTests`) verifica que el contexto de Spring cargue. Como levanta la aplicación completa, requiere PostgreSQL disponible y credenciales válidas para la configuración activa.