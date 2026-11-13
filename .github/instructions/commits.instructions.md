# Instrucciones para Mensajes de Commit (Conventional Commits)

Escribe siempre los mensajes de commit en español y siguiendo estrictamente el estándar de Conventional Commits.

## Estructura del Mensaje
La estructura debe seguir este formato exacto:
<tipo>(<alcance_opcional>): <descripción corta en minúsculas y en tiempo imperativo>

- El mensaje debe ser directo, conciso y no superar los 50 caracteres.
- Si los cambios afectan a un módulo o componente específico, añade el contexto entre paréntesis como (alcance). Ejemplo: `feat(paciente): ...` o `fix(converter): ...`.

## Tipos de Commit Permitidos

Usa obligatoriamente una de las siguientes etiquetas según el tipo de cambio detectado en el código:

- **feat**: Usa cuando agregues una nueva funcionalidad o capacidad al sistema.
  _Ejemplo:_ `feat(paciente): agregar endpoint para registrar nuevo paciente`

- **fix**: Usa cuando corriges un error (bug) que causaba un mal funcionamiento.
  _Ejemplo:_ `fix(converter): manejar códigos no válidos devolviendo NO_DEFINIDO`

- **refactor**: Usa cuando mejoras el código sin cambiar su comportamiento externo (limpieza, mejor estructura, nombres más claros, optimizaciones internas).
  _Ejemplo:_ `refactor(service): optimizar lógica de mapeo de DTOs`

- **chore**: Usa para tareas de mantenimiento o cambios que no afectan el código de negocio (actualización de herramientas, configuraciones generales, dependencias).
  _Ejemplo:_ `chore: actualizar versión de Spring Boot a 3.3.2`

- **docs**: Usa cuando solo cambies o agregues documentación (README, comentarios de código, Wiki, etc.).
  _Ejemplo:_ `docs: agregar descripción de endpoints en README`

- **style**: Usa cuando hagas cambios de formato o estilo visual que no afectan la lógica del código (espacios, formateo de líneas, orden de importaciones, etc.).
  _Ejemplo:_ `style: aplicar formato con IntelliJ Code Style`

- **test**: Usa cuando agregues, corrijas o modifiques pruebas (unitarias, de integración, mocks, etc.).
  _Ejemplo:_ `test(converter): agregar pruebas para valores fuera de rango`

- **perf**: Usa específicamente cuando el cambio esté enfocado en mejorar el rendimiento o la eficiencia del sistema.
  _Ejemplo:_ `perf(repository): optimizar consulta JPA con fetch join`

- **build**: Usa para cambios que afecten directamente el proceso de construcción (build) del proyecto o dependencias de empaquetado.
  _Ejemplo:_ `build: agregar plugin de cobertura Jacoco`

- **ci**: Usa para cambios en la configuración de integración continua y despliegue continuo (CI/CD) como GitHub Actions, Jenkins, Dockerfiles de pipeline, etc.
  _Ejemplo:_ `ci: agregar workflow para tests automáticos`

- **revert**: Usa únicamente cuando estés revirtiendo un commit anterior por completo.
  _Ejemplo:_ `revert: revertir cambio en converter que rompía la carga de pacientes`
