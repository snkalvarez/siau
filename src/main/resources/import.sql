-- ============================================================
-- DATOS INICIALES: ENCUESTAS_TIPO
-- ============================================================
INSERT INTO encuestas_tipo (id, codigo,nombre,descripcion,activo,creado_en) VALUES ('00000000-0000-4000-8000-000000000001', 'SATISFACCION_USUARIO','Encuesta de Satisfacción del Usuario Beneficiario de la Prestación del Servicio','Conocer la percepción de los usuarios frente al servicio prestado por parte de los procesos misionales del Hospital Universitario San José de Popayán E.S.E.',TRUE,CURRENT_TIMESTAMP);
-- ============================================================
-- DOCUMENTACIÓN DE LA TABLA: ENCUESTAS_TIPO
-- ============================================================
COMMENT ON TABLE encuestas_tipo IS 'Catálogo que almacena los tipos de encuestas disponibles en el sistema. Define las encuestas que pueden asociarse a los diferentes servicios hospitalarios.';
-- ============================================================
-- DOCUMENTACIÓN DE LAS COLUMNAS
-- ============================================================
COMMENT ON COLUMN encuestas_tipo.id IS 'Identificador UUID único del tipo de encuesta.';
COMMENT ON COLUMN encuestas_tipo.codigo IS 'Código funcional único que identifica el tipo de encuesta. Ejemplo: SATISFACCION_USUARIO.';
COMMENT ON COLUMN encuestas_tipo.nombre IS 'Nombre descriptivo del tipo de encuesta que se muestra en la interfaz de usuario.';
COMMENT ON COLUMN encuestas_tipo.descripcion IS 'Descripción general, finalidad y contexto del tipo de encuesta.';
COMMENT ON COLUMN encuestas_tipo.activo IS 'Indica si el tipo de encuesta está habilitado para su utilización. Permite desactivarlo sin eliminar su configuración ni sus registros históricos.';
COMMENT ON COLUMN encuestas_tipo.creado_en IS 'Fecha y hora en que se creó el registro. Se asigna automáticamente y no puede modificarse.';
COMMENT ON COLUMN encuestas_tipo.actualizado_en IS 'Fecha y hora de la última modificación del registro. Permanece NULL hasta que se realiza una actualización.';

-- ============================================================
-- DATOS INICIALES: PREGUNTAS
-- ============================================================
INSERT INTO preguntas (id, activa, obligatoria, orden, requiere_observacion_baja, actualizado_en, creado_en, encuesta_tipo_id, numero, tipo_respuesta, codigo, enunciado) VALUES ('00000000-0000-4000-8000-000000000101', true, true, 1, true, NULL, NOW(), '00000000-0000-4000-8000-000000000001', 'P1', 'ESCALA_1_5', 'TRATO_PERSONAL_ADMINISTRATIVO', '¿Cómo califica el trato recibido por parte del personal administrativo (vigilantes, admisiones, facturadores y orientadores)?');
INSERT INTO preguntas (id, activa, obligatoria, orden, requiere_observacion_baja, actualizado_en, creado_en, encuesta_tipo_id, numero, tipo_respuesta, codigo, enunciado) VALUES ('00000000-0000-4000-8000-000000000102', true, true, 2, true, NULL, NOW(), '00000000-0000-4000-8000-000000000001', 'P2', 'ESCALA_1_5', 'TRATO_PERSONAL_MEDICO', '¿Cómo califica el trato recibido por parte del personal médico?');
INSERT INTO preguntas (id, activa, obligatoria, orden, requiere_observacion_baja, actualizado_en, creado_en, encuesta_tipo_id, numero, tipo_respuesta, codigo, enunciado) VALUES ('00000000-0000-4000-8000-000000000103', true, true, 3, true, NULL, NOW(), '00000000-0000-4000-8000-000000000001', 'P3', 'ESCALA_1_5', 'TRATO_PERSONAL_ENFERMERIA', '¿Cómo califica el trato recibido por parte del personal de enfermería?');
INSERT INTO preguntas (id, activa, obligatoria, orden, requiere_observacion_baja, actualizado_en, creado_en, encuesta_tipo_id, numero, tipo_respuesta, codigo, enunciado) VALUES ('00000000-0000-4000-8000-000000000104', true, true, 4, true, NULL, NOW(), '00000000-0000-4000-8000-000000000001', 'P4', 'ESCALA_1_5', 'INFORMACION_ENFERMEDAD_TRATAMIENTO', '¿La información que recibió sobre su enfermedad, exámenes y tratamiento fue oportuna, clara y comprensible?');
INSERT INTO preguntas (id, activa, obligatoria, orden, requiere_observacion_baja, actualizado_en, creado_en, encuesta_tipo_id, numero, tipo_respuesta, codigo, enunciado) VALUES ('00000000-0000-4000-8000-000000000105', true, true, 5, true, NULL, NOW(), '00000000-0000-4000-8000-000000000001', 'P5', 'ESCALA_1_5', 'INFORMACION_EGRESO', '¿La información recibida al momento del egreso fue suficiente y clara respecto a órdenes, resultados, cuidados, recomendaciones y signos de alarma?');
INSERT INTO preguntas (id, activa, obligatoria, orden, requiere_observacion_baja, actualizado_en, creado_en, encuesta_tipo_id, numero, tipo_respuesta, codigo, enunciado) VALUES ('00000000-0000-4000-8000-000000000106', true, true, 6, true, NULL, NOW(), '00000000-0000-4000-8000-000000000001', 'P6', 'ESCALA_1_5', 'PRIVACIDAD_CORPORAL', '¿Se respetó su privacidad corporal durante la valoración, realización de exámenes y procedimientos?');
INSERT INTO preguntas (id, activa, obligatoria, orden, requiere_observacion_baja, actualizado_en, creado_en, encuesta_tipo_id, numero, tipo_respuesta, codigo, enunciado) VALUES ('00000000-0000-4000-8000-000000000107', true, true, 7, true, NULL, NOW(), '00000000-0000-4000-8000-000000000001', 'P7', 'ESCALA_1_5', 'PRIVACIDAD_INFORMACION', '¿Se mantuvo la privacidad y reserva de la información relacionada con su enfermedad y tratamiento?');
INSERT INTO preguntas (id, activa, obligatoria, orden, requiere_observacion_baja, actualizado_en, creado_en, encuesta_tipo_id, numero, tipo_respuesta, codigo, enunciado) VALUES ('00000000-0000-4000-8000-000000000108', true, true, 8, true, NULL, NOW(), '00000000-0000-4000-8000-000000000001', 'P8', 'ESCALA_1_5', 'TIEMPO_ESPERA', '¿Considera que el tiempo de espera para recibir la atención fue adecuado?');
INSERT INTO preguntas (id, activa, obligatoria, orden, requiere_observacion_baja, actualizado_en, creado_en, encuesta_tipo_id, numero, tipo_respuesta, codigo, enunciado) VALUES ('00000000-0000-4000-8000-000000000109', true, true, 9, true, NULL, NOW(), '00000000-0000-4000-8000-000000000001', 'P9', 'ESCALA_1_5', 'CONDICIONES_INSTALACIONES', '¿Cómo califica la limpieza, comodidad y orden de las instalaciones del hospital?');
INSERT INTO preguntas (id, activa, obligatoria, orden, requiere_observacion_baja, actualizado_en, creado_en, encuesta_tipo_id, numero, tipo_respuesta, codigo, enunciado) VALUES ('00000000-0000-4000-8000-00000000010a', true, true, 10, false, NULL, NOW(), '00000000-0000-4000-8000-000000000001', 'P10', 'SI_NO', 'COMUNICACION_DERECHOS_DEBERES', '¿Le informaron sobre sus derechos y deberes como usuario?');
INSERT INTO preguntas (id, activa, obligatoria, orden, requiere_observacion_baja, actualizado_en, creado_en, encuesta_tipo_id, numero, tipo_respuesta, codigo, enunciado) VALUES ('00000000-0000-4000-8000-00000000010b', true, true, 11, false, NULL, NOW(), '00000000-0000-4000-8000-000000000001', 'P11', 'SI_NO', 'INFORMACION_PQRSF', '¿Le brindaron información sobre los canales para presentar peticiones, quejas, reclamos, sugerencias y felicitaciones (PQRSF)?');
INSERT INTO preguntas (id, activa, obligatoria, orden, requiere_observacion_baja, actualizado_en, creado_en, encuesta_tipo_id, numero, tipo_respuesta, codigo, enunciado) VALUES ('00000000-0000-4000-8000-00000000010c', true, true, 12, true, NULL, NOW(), '00000000-0000-4000-8000-000000000001', 'P12', 'ESCALA_1_5', 'SATISFACCION_GLOBAL', 'En términos generales, ¿qué tan satisfecho se encuentra con el servicio recibido?');
INSERT INTO preguntas (id, activa, obligatoria, orden, requiere_observacion_baja, actualizado_en, creado_en, encuesta_tipo_id, numero, tipo_respuesta, codigo, enunciado) VALUES ('00000000-0000-4000-8000-00000000010d', true, true, 13, false, NULL, NOW(), '00000000-0000-4000-8000-000000000001', 'P13', 'OPCION_UNICA', 'INTENCION_RECOMENDAR', '¿Recomendaría los servicios del Hospital Universitario San José de Popayán E.S.E. a sus familiares y amigos?');
INSERT INTO preguntas (id, activa, obligatoria, orden, requiere_observacion_baja, actualizado_en, creado_en, encuesta_tipo_id, numero, tipo_respuesta, codigo, enunciado) VALUES ('00000000-0000-4000-8000-00000000010e', true, true, 14, true, NULL, NOW(), '00000000-0000-4000-8000-000000000001', 'P13A', 'ESCALA_1_10', 'CALIFICACION_RECOMENDACION', 'En una escala de 1 a 10, ¿qué tan probable es que recomiende los servicios del hospital a sus familiares y amigos?');
INSERT INTO preguntas (id, activa, obligatoria, orden, requiere_observacion_baja, actualizado_en, creado_en, encuesta_tipo_id, numero, tipo_respuesta, codigo, enunciado) VALUES ('00000000-0000-4000-8000-00000000010f', true, true, 15, false, NULL, NOW(), '00000000-0000-4000-8000-000000000001', 'P14', 'TEXTO', 'ASPECTOS_MAS_GUSTARON', '¿Qué fue lo que más le gustó del servicio recibido?');
INSERT INTO preguntas (id, activa, obligatoria, orden, requiere_observacion_baja, actualizado_en, creado_en, encuesta_tipo_id, numero, tipo_respuesta, codigo, enunciado) VALUES ('00000000-0000-4000-8000-000000000110', true, true, 16, false, NULL, NOW(), '00000000-0000-4000-8000-000000000001', 'P15', 'TEXTO', 'ASPECTOS_MENOS_GUSTARON', '¿Qué fue lo que menos le gustó del servicio recibido o qué aspectos considera que debemos mejorar?');
-- ============================================================
-- DOCUMENTACIÓN DE LA TABLA: PREGUNTAS
-- ============================================================
COMMENT ON TABLE preguntas IS 'Almacena las preguntas configuradas para cada tipo de encuesta.';
-- ============================================================
-- DOCUMENTACIÓN DE LAS COLUMNAS
-- ============================================================
COMMENT ON COLUMN preguntas.id IS 'Identificador único de la pregunta.';
COMMENT ON COLUMN preguntas.encuesta_tipo_id IS 'Identificador del tipo de encuesta al que pertenece la pregunta. Referencia a la tabla encuestas_tipo.';
COMMENT ON COLUMN preguntas.numero IS 'Número o identificador visible de la pregunta dentro del formulario, por ejemplo P1, P2 o P13A.';
COMMENT ON COLUMN preguntas.codigo IS 'Código único de la pregunta dentro de un tipo de encuesta. Se utiliza como identificador técnico para consultas y procesamiento.';
COMMENT ON COLUMN preguntas.enunciado IS 'Texto completo de la pregunta que se presenta al usuario en el formulario de encuesta.';
COMMENT ON COLUMN preguntas.tipo_respuesta IS 'Define el tipo de respuesta permitido para la pregunta, por ejemplo ESCALA_1_5, ESCALA_1_10, SI_NO, OPCION_UNICA o TEXTO.';
COMMENT ON COLUMN preguntas.obligatoria IS 'Indica si el usuario debe responder obligatoriamente la pregunta para completar la encuesta.';
COMMENT ON COLUMN preguntas.requiere_observacion_baja IS 'Indica si la pregunta requiere una observación adicional cuando la calificación obtenida es baja, según las reglas definidas para el tipo de respuesta.';
COMMENT ON COLUMN preguntas.orden IS 'Posición en la que se presenta la pregunta dentro del formulario de encuesta.';
COMMENT ON COLUMN preguntas.activa IS 'Indica si la pregunta se encuentra habilitada para ser utilizada en nuevas encuestas.';
COMMENT ON COLUMN preguntas.creado_en IS 'Fecha y hora en que se creó el registro de la pregunta.';
COMMENT ON COLUMN preguntas.actualizado_en IS 'Fecha y hora de la última modificación del registro. Permanece NULL mientras la pregunta no haya sido actualizada.';

-- ============================================================
-- DOCUMENTACIÓN DE LA TABLA: OPCIONES_RESPUESTA
-- ============================================================
INSERT INTO opciones_respuesta (id, activa, orden, valor_numerico, pregunta_id, codigo, etiqueta) VALUES ('00000000-0000-4000-8000-000000000201', true, 1, 1, '00000000-0000-4000-8000-00000000010a', 'SI', 'Sí');
INSERT INTO opciones_respuesta (id, activa, orden, valor_numerico, pregunta_id, codigo, etiqueta) VALUES ('00000000-0000-4000-8000-000000000202', true, 2, 0, '00000000-0000-4000-8000-00000000010a', 'NO', 'No');
INSERT INTO opciones_respuesta (id, activa, orden, valor_numerico, pregunta_id, codigo, etiqueta) VALUES ('00000000-0000-4000-8000-000000000203', true, 1, 1, '00000000-0000-4000-8000-00000000010b', 'SI', 'Sí');
INSERT INTO opciones_respuesta (id, activa, orden, valor_numerico, pregunta_id, codigo, etiqueta) VALUES ('00000000-0000-4000-8000-000000000204', true, 2, 0, '00000000-0000-4000-8000-00000000010b', 'NO', 'No');
INSERT INTO opciones_respuesta (id, activa, orden, valor_numerico, pregunta_id, codigo, etiqueta) VALUES ('00000000-0000-4000-8000-000000000205', true, 1, NULL, '00000000-0000-4000-8000-00000000010d', 'DEFINITIVAMENTE_NO', 'Definitivamente NO');
INSERT INTO opciones_respuesta (id, activa, orden, valor_numerico, pregunta_id, codigo, etiqueta) VALUES ('00000000-0000-4000-8000-000000000206', true, 2, NULL, '00000000-0000-4000-8000-00000000010d', 'PROBABLEMENTE_NO', 'Probablemente NO');
INSERT INTO opciones_respuesta (id, activa, orden, valor_numerico, pregunta_id, codigo, etiqueta) VALUES ('00000000-0000-4000-8000-000000000207', true, 3, NULL, '00000000-0000-4000-8000-00000000010d', 'PROBABLEMENTE_SI', 'Probablemente SÍ');
INSERT INTO opciones_respuesta (id, activa, orden, valor_numerico, pregunta_id, codigo, etiqueta) VALUES ('00000000-0000-4000-8000-000000000208', true, 4, NULL, '00000000-0000-4000-8000-00000000010d', 'DEFINITIVAMENTE_SI', 'Definitivamente SÍ');
-- ============================================================
-- DOCUMENTACIÓN DE LA TABLA: OPCIONES_RESPUESTA
-- ============================================================
COMMENT ON TABLE opciones_respuesta IS 'Catálogo de opciones de respuesta asociadas a las preguntas de las encuestas.';
-- ============================================================
-- DOCUMENTACIÓN DE LAS COLUMNAS
-- ============================================================
COMMENT ON COLUMN opciones_respuesta.id IS 'Identificador único de la opción de respuesta.';
COMMENT ON COLUMN opciones_respuesta.pregunta_id IS 'Identificador de la pregunta a la que pertenece esta opción de respuesta.';
COMMENT ON COLUMN opciones_respuesta.codigo IS 'Código identificador de la opción de respuesta dentro de la pregunta.';
COMMENT ON COLUMN opciones_respuesta.etiqueta IS 'Descripción de la opción de respuesta que se muestra al usuario.';
COMMENT ON COLUMN opciones_respuesta.valor_numerico IS 'Valor numérico asociado a la opción de respuesta, cuando corresponde. Puede ser NULL cuando la opción no tiene equivalencia numérica.';
COMMENT ON COLUMN opciones_respuesta.orden IS 'Orden de presentación de la opción de respuesta dentro de la pregunta.';
COMMENT ON COLUMN opciones_respuesta.activa IS 'Indica si la opción de respuesta está habilitada para su utilización.';
-- ============================================================
-- DOCUMENTACIÓN DE LA TABLA: SERVICIO
-- ============================================================
INSERT INTO servicios (id, nombre, descripcion, activo) VALUES ('00000000-0000-4000-8000-000000000301', 'Servicio Urgencias', 'Servicio urgencias del hospital que abarca todas las áreas y especialidades.', TRUE);
-- ============================================================
-- DOCUMENTACIÓN DE LA TABLA: SERVICIO
-- ============================================================
COMMENT ON TABLE servicios IS 'Catálogo que almacena los servicios hospitalarios disponibles para la prestación de atención a los usuarios.';
-- ============================================================
-- DOCUMENTACIÓN DE LAS COLUMNAS
-- ============================================================
COMMENT ON COLUMN servicios.id IS 'Identificador único del servicio hospitalario.';
COMMENT ON COLUMN servicios.nombre IS 'Nombre descriptivo del servicio hospitalario que se muestra en la interfaz de usuario.';
COMMENT ON COLUMN servicios.descripcion IS 'Descripción general del servicio hospitalario, incluyendo su finalidad, alcance y áreas de atención.';
COMMENT ON COLUMN servicios.activo IS 'Indica si el servicio hospitalario está habilitado para su utilización. Permite desactivarlo sin eliminar su configuración ni sus registros históricos.';


COMMENT ON TABLE servicios_encuestas_tipo IS 'Tabla intermedia que configura los tipos de encuestas disponibles para cada servicio hospitalario. Permite habilitar o deshabilitar una configuración sin eliminarla ni afectar las encuestas históricas asociadas.';
COMMENT ON COLUMN servicios_encuestas_tipo.id IS 'Identificador único de la configuración entre un servicio y un tipo de encuesta.';
COMMENT ON COLUMN servicios_encuestas_tipo.servicio_id IS 'Identificador del servicio hospitalario al que se asocia el tipo de encuesta.';
COMMENT ON COLUMN servicios_encuestas_tipo.encuesta_tipo_id IS 'Identificador del tipo de encuesta habilitado para el servicio hospitalario.';
COMMENT ON COLUMN servicios_encuestas_tipo.activo IS 'Indica si la configuración está habilitada para permitir el registro de nuevas encuestas en el servicio correspondiente.';
COMMENT ON COLUMN servicios_encuestas_tipo.creado_en IS 'Fecha y hora en que se creó la asociación entre el servicio y el tipo de encuesta.';
INSERT INTO servicios_encuestas_tipo (id, servicio_id, encuesta_tipo_id, activo, creado_en) VALUES ('00000000-0000-4000-8000-000000000401', '00000000-0000-4000-8000-000000000301', '00000000-0000-4000-8000-000000000001', TRUE, CURRENT_TIMESTAMP);


COMMENT ON TABLE encuestas IS 'Almacena las encuestas individuales iniciadas o diligenciadas por los usuarios. Cada registro corresponde a una aplicación de un tipo de encuesta en un servicio hospitalario específico.';
COMMENT ON COLUMN encuestas.id IS 'Identificador único de la encuesta individual.';
COMMENT ON COLUMN encuestas.servicio_encuesta_tipo_id IS 'Identificador de la configuración que determina el servicio hospitalario y el tipo de encuesta al que pertenece la encuesta.';
COMMENT ON COLUMN encuestas.fecha IS 'Fecha y hora correspondiente a la aplicación de la encuesta.';
COMMENT ON COLUMN encuestas.genero IS 'Género reportado por el usuario al diligenciar la encuesta.';
COMMENT ON COLUMN encuestas.edad IS 'Edad del usuario al momento de diligenciar la encuesta.';
COMMENT ON COLUMN encuestas.estado IS 'Estado actual de la encuesta, por ejemplo BORRADOR o el estado definido para indicar su finalización.';
COMMENT ON COLUMN encuestas.creada_en IS 'Fecha y hora en que se creó el registro de la encuesta.';
COMMENT ON COLUMN encuestas.actualizada_en IS 'Fecha y hora de la última modificación de la encuesta. Permanece NULL mientras no haya sido actualizada.';
INSERT INTO encuestas (id, servicio_encuesta_tipo_id, fecha, genero, edad, estado, creada_en, actualizada_en) VALUES ('550e8400-e29b-41d4-a716-446655440000', '00000000-0000-4000-8000-000000000401', NOW(), 'M', 35, 'BORRADOR', NOW(), NULL);

COMMENT ON TABLE respuestas IS 'Almacena las respuestas registradas para cada pregunta de una encuesta individual. Permite guardar valores numéricos, opciones seleccionadas o respuestas de texto, según el tipo de pregunta.';
COMMENT ON COLUMN respuestas.id IS 'Identificador único de la respuesta.';
COMMENT ON COLUMN respuestas.encuesta_id IS 'Identificador de la encuesta individual a la que pertenece la respuesta.';
COMMENT ON COLUMN respuestas.pregunta_id IS 'Identificador de la pregunta que está siendo respondida.';
COMMENT ON COLUMN respuestas.valor_numerico IS 'Valor numérico registrado como respuesta, utilizado principalmente en preguntas con escalas de calificación.';
COMMENT ON COLUMN respuestas.opcion_id IS 'Identificador de la opción seleccionada por el usuario, cuando la pregunta utiliza opciones de respuesta predefinidas.';
COMMENT ON COLUMN respuestas.valor_texto IS 'Texto libre registrado por el usuario como respuesta a una pregunta abierta.';
COMMENT ON COLUMN respuestas.respondida_en IS 'Fecha y hora en que se registró la respuesta.';
INSERT INTO respuestas (id, encuesta_id, pregunta_id, valor_numerico, respondida_en) VALUES ('550e8400-e29b-41d4-a716-446655440001', '550e8400-e29b-41d4-a716-446655440000', '00000000-0000-4000-8000-000000000101', 4, CURRENT_TIMESTAMP);
INSERT INTO respuestas (id, encuesta_id, pregunta_id, valor_numerico, respondida_en) VALUES ('550e8400-e29b-41d4-a716-446655440002', '550e8400-e29b-41d4-a716-446655440000', '00000000-0000-4000-8000-000000000102', 5, CURRENT_TIMESTAMP);
INSERT INTO respuestas (id, encuesta_id, pregunta_id, opcion_id, respondida_en) VALUES ('550e8400-e29b-41d4-a716-446655440003', '550e8400-e29b-41d4-a716-446655440000', '00000000-0000-4000-8000-00000000010a', '00000000-0000-4000-8000-000000000201', CURRENT_TIMESTAMP);
INSERT INTO respuestas (id, encuesta_id, pregunta_id, opcion_id, respondida_en) VALUES ('550e8400-e29b-41d4-a716-446655440004', '550e8400-e29b-41d4-a716-446655440000', '00000000-0000-4000-8000-00000000010b', '00000000-0000-4000-8000-000000000204', CURRENT_TIMESTAMP);
INSERT INTO respuestas (id, encuesta_id, pregunta_id, opcion_id, respondida_en) VALUES ('550e8400-e29b-41d4-a716-446655440005', '550e8400-e29b-41d4-a716-446655440000', '00000000-0000-4000-8000-00000000010d', '00000000-0000-4000-8000-000000000208', CURRENT_TIMESTAMP);
INSERT INTO respuestas (id, encuesta_id, pregunta_id, valor_numerico, respondida_en) VALUES ('550e8400-e29b-41d4-a716-446655440006', '550e8400-e29b-41d4-a716-446655440000', '00000000-0000-4000-8000-00000000010e', 9, CURRENT_TIMESTAMP);
INSERT INTO respuestas (id, encuesta_id, pregunta_id, valor_texto, respondida_en) VALUES ('550e8400-e29b-41d4-a716-446655440007', '550e8400-e29b-41d4-a716-446655440000', '00000000-0000-4000-8000-00000000010f', 'La atención del personal médico.', CURRENT_TIMESTAMP);
INSERT INTO respuestas (id, encuesta_id, pregunta_id, valor_texto, respondida_en) VALUES ('550e8400-e29b-41d4-a716-446655440008', '550e8400-e29b-41d4-a716-446655440000', '00000000-0000-4000-8000-000000000110', 'El tiempo de espera.', CURRENT_TIMESTAMP);