package com.husjp.siau.entity;

import jakarta.persistence.JoinColumn;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class ForeignKeyMappingsTest {

    @Test
    void foreignKeysHaveExplicitNames() throws NoSuchFieldException {
        assertForeignKeyName(Encuesta.class, "servicioEncuestaTipo", "fk_encuestas_servicios_encuestas_tipo");
        assertForeignKeyName(ObservacionRespuesta.class, "respuesta", "fk_observaciones_respuesta_respuestas");
        assertForeignKeyName(OpcionRespuesta.class, "pregunta", "fk_opciones_respuesta_preguntas");
        assertForeignKeyName(Pregunta.class, "encuestaTipo", "fk_preguntas_encuestas_tipo");
        assertForeignKeyName(Respuesta.class, "encuesta", "fk_respuestas_encuestas");
        assertForeignKeyName(Respuesta.class, "pregunta", "fk_respuestas_preguntas");
        assertForeignKeyName(Respuesta.class, "opcion", "fk_respuestas_opciones_respuesta");
        assertForeignKeyName(ServicioEncuestaTipo.class, "servicio", "fk_servicios_encuestas_tipo_servicios");
        assertForeignKeyName(ServicioEncuestaTipo.class, "encuestaTipo", "fk_servicios_encuestas_tipo_encuestas_tipo");
    }

    private void assertForeignKeyName(Class<?> entityType, String fieldName, String expectedName)
            throws NoSuchFieldException {
        JoinColumn joinColumn = entityType.getDeclaredField(fieldName).getAnnotation(JoinColumn.class);

        assertNotNull(joinColumn, () -> entityType.getSimpleName() + "." + fieldName + " debe tener @JoinColumn");
        assertEquals(expectedName, joinColumn.foreignKey().name());
    }
}