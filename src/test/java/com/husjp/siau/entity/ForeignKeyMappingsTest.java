package com.husjp.siau.entity;

import com.husjp.siau.controllers.EncuestaTipoRestController;
import com.husjp.siau.controllers.PreguntasRestContoller;
import com.husjp.siau.dto.response.EncuestaTipoResDTO;
import com.husjp.siau.dto.response.OpcionRespuestaResDTO;
import com.husjp.siau.dto.response.PreguntaResDTO;
import com.husjp.siau.dto.response.ServicioResDTO;
import com.husjp.siau.repository.EncuestaTipoRepository;
import com.husjp.siau.repository.PreguntaRepository;
import com.husjp.siau.repository.ServicioRepository;
import com.husjp.siau.service.EncuestaTipoService;
import com.husjp.siau.service.PreguntaService;
import com.husjp.siau.service.impl.EncuestaTipoServiceImpl;
import com.husjp.siau.service.impl.PreguntaServiceImpl;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import org.junit.jupiter.api.Test;

import java.lang.reflect.ParameterizedType;
import java.util.UUID;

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

    @Test
    void allEntitiesUseGeneratedUuidIdentifiers() throws NoSuchFieldException {
        assertUuidIdentifier(EncuestaTipo.class);
        assertUuidIdentifier(OpcionRespuesta.class);
        assertUuidIdentifier(Pregunta.class);
        assertUuidIdentifier(Servicio.class);
        assertUuidIdentifier(ServicioEncuestaTipo.class);
        assertUuidIdentifier(Encuesta.class);
        assertUuidIdentifier(Respuesta.class);
        assertUuidIdentifier(ObservacionRespuesta.class);
    }

    @Test
    void apiDtosServicesAndRepositoriesUseUuidIdentifiers() throws ReflectiveOperationException {
        assertUuidIdField(EncuestaTipoResDTO.class);
        assertUuidIdField(OpcionRespuestaResDTO.class);
        assertUuidIdField(PreguntaResDTO.class);
        assertUuidIdField(ServicioResDTO.class);

        assertUuidParameter(EncuestaTipoRestController.class, "obtenerEncuestaTipo");
        assertUuidParameter(PreguntasRestContoller.class, "obtenerPreguntasActivas");
        assertUuidParameter(EncuestaTipoService.class, "obtenerEncuestaTipo");
        assertUuidParameter(PreguntaService.class, "obtenerPreguntasActivas");
        assertUuidParameter(EncuestaTipoServiceImpl.class, "obtenerEncuestaTipo");
        assertUuidParameter(PreguntaServiceImpl.class, "obtenerPreguntasActivas");
        assertUuidParameter(EncuestaTipoRepository.class, "findByServiciosEncuestas_Servicio_Id");
        assertUuidParameter(PreguntaRepository.class, "findByEncuestaTipo_IdAndActivaTrueOrderByOrdenAsc");

        assertJpaRepositoryUsesUuid(EncuestaTipoRepository.class);
        assertJpaRepositoryUsesUuid(PreguntaRepository.class);
        assertJpaRepositoryUsesUuid(ServicioRepository.class);
    }

    private void assertForeignKeyName(Class<?> entityType, String fieldName, String expectedName)
            throws NoSuchFieldException {
        JoinColumn joinColumn = entityType.getDeclaredField(fieldName).getAnnotation(JoinColumn.class);

        assertNotNull(joinColumn, () -> entityType.getSimpleName() + "." + fieldName + " debe tener @JoinColumn");
        assertEquals(expectedName, joinColumn.foreignKey().name());
    }

    private void assertUuidIdentifier(Class<?> entityType) throws NoSuchFieldException {
        var idField = entityType.getDeclaredField("id");
        var generatedValue = idField.getAnnotation(GeneratedValue.class);

        assertNotNull(idField.getAnnotation(Id.class));
        assertEquals(UUID.class, idField.getType());
        assertNotNull(generatedValue);
        assertEquals(GenerationType.UUID, generatedValue.strategy());
    }

    private void assertUuidIdField(Class<?> type) throws NoSuchFieldException {
        assertEquals(UUID.class, type.getDeclaredField("id").getType());
    }

    private void assertUuidParameter(Class<?> type, String methodName) throws NoSuchMethodException {
        var method = type.getDeclaredMethod(methodName, UUID.class);

        assertEquals(UUID.class, method.getParameterTypes()[0]);
    }

    private void assertJpaRepositoryUsesUuid(Class<?> repositoryType) {
        var repository = (ParameterizedType) repositoryType.getGenericInterfaces()[0];

        assertEquals(UUID.class, repository.getActualTypeArguments()[1]);
    }
}