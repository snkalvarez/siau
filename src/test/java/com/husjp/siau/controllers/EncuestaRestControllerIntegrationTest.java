package com.husjp.siau.controllers;

import com.husjp.siau.SiauApplication;
import com.husjp.siau.entity.Encuesta;
import com.husjp.siau.entity.EncuestaTipo;
import com.husjp.siau.entity.EstadoEncuesta;
import com.husjp.siau.entity.OpcionRespuesta;
import com.husjp.siau.entity.Pregunta;
import com.husjp.siau.entity.Servicio;
import com.husjp.siau.entity.ServicioEncuestaTipo;
import com.husjp.siau.entity.TipoRespuesta;
import com.husjp.siau.repository.EncuestaRepository;
import com.husjp.siau.repository.EncuestaTipoRepository;
import com.husjp.siau.repository.OpcionRespuestaRepository;
import com.husjp.siau.repository.PreguntaRepository;
import com.husjp.siau.repository.RespuestaRepository;
import com.husjp.siau.repository.ServicioEncuestaTipoRepository;
import com.husjp.siau.repository.ServicioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.webAppContextSetup;

@SpringBootTest(classes = SiauApplication.class)
@Transactional
class EncuestaRestControllerIntegrationTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private ServicioRepository servicioRepository;

    @Autowired
    private EncuestaTipoRepository encuestaTipoRepository;

    @Autowired
    private ServicioEncuestaTipoRepository servicioEncuestaTipoRepository;

    @Autowired
    private EncuestaRepository encuestaRepository;

    @Autowired
    private PreguntaRepository preguntaRepository;

    @Autowired
    private OpcionRespuestaRepository opcionRespuestaRepository;

    @Autowired
    private RespuestaRepository respuestaRepository;

    private MockMvc mockMvc;
    private Servicio servicio;
    private EncuestaTipo encuestaTipo;
    private ServicioEncuestaTipo configuracion;
    private Pregunta preguntaEscala;
    private Pregunta preguntaOpcion;
    private Pregunta preguntaTexto;
    private Pregunta otraPreguntaOpcion;
    private Pregunta preguntaInactiva;
    private Pregunta preguntaDeOtroTipo;
    private OpcionRespuesta opcionSi;
    private OpcionRespuesta opcionInactiva;
    private OpcionRespuesta opcionDeOtraPregunta;
    private Encuesta encuesta;

    @BeforeEach
    void prepararDatos() {
        mockMvc = webAppContextSetup(webApplicationContext).build();

        servicio = new Servicio();
        servicio.setNombre("Servicio integración " + UUID.randomUUID());
        servicio = servicioRepository.saveAndFlush(servicio);

        encuestaTipo = new EncuestaTipo();
        encuestaTipo.setCodigo("TIPO_" + UUID.randomUUID());
        encuestaTipo.setNombre("Encuesta de integración");
        encuestaTipo = encuestaTipoRepository.saveAndFlush(encuestaTipo);

        configuracion = new ServicioEncuestaTipo();
        configuracion.setServicio(servicio);
        configuracion.setEncuestaTipo(encuestaTipo);
        configuracion = servicioEncuestaTipoRepository.saveAndFlush(configuracion);

        preguntaEscala = crearPregunta("ESCALA", TipoRespuesta.ESCALA_1_5, true);
        preguntaOpcion = crearPregunta("OPCION", TipoRespuesta.SI_NO, false);
        preguntaTexto = crearPregunta("TEXTO", TipoRespuesta.TEXTO, false);
        otraPreguntaOpcion = crearPregunta("OTRA_OPCION", TipoRespuesta.OPCION_UNICA, false);
        preguntaInactiva = crearPregunta("INACTIVA", TipoRespuesta.ESCALA_1_5, false);
        preguntaInactiva.setActiva(false);
        preguntaRepository.saveAndFlush(preguntaInactiva);

        var otroTipo = new EncuestaTipo();
        otroTipo.setCodigo("OTRO_TIPO_" + UUID.randomUUID());
        otroTipo.setNombre("Otro tipo de encuesta");
        otroTipo = encuestaTipoRepository.saveAndFlush(otroTipo);
        preguntaDeOtroTipo = crearPregunta(otroTipo, "OTRO_TIPO", TipoRespuesta.ESCALA_1_5, false);

        opcionSi = crearOpcion(preguntaOpcion, "SI", "Sí", (short) 1, true);
        crearOpcion(preguntaOpcion, "NO", "No", (short) 2, true);
        opcionInactiva = crearOpcion(preguntaOpcion, "INACTIVA", "Inactiva", (short) 3, false);
        opcionDeOtraPregunta = crearOpcion(otraPreguntaOpcion, "OTRA", "Otra pregunta", (short) 1, true);

        encuesta = new Encuesta();
        encuesta.setServicioEncuestaTipo(configuracion);
        encuesta.setEstado(EstadoEncuesta.BORRADOR);
        encuesta = encuestaRepository.saveAndFlush(encuesta);
    }

    @Test
    void creaEncuestaYGuardaRespuestasDeDistintosTipos() throws Exception {
        var crear = """
                {"servicioId":"%s","encuestaTipoId":"%s","genero":"F","edad":34}
                """.formatted(servicio.getId(), encuestaTipo.getId());
        var resultadoCrear = mockMvc.perform(post("/encuestas")
                        .contentType(APPLICATION_JSON)
                        .content(crear))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.estado").value("BORRADOR"))
                .andExpect(jsonPath("$.genero").value("F"))
                .andReturn();
        UUID encuestaCreadaId = extraerUuid(resultadoCrear.getResponse().getContentAsString(), "id");

        var lote = """
                {"respuestas":[
                  {"preguntaId":"%s","valorNumerico":2,"observacion":"Debe mejorar"},
                  {"preguntaId":"%s","opcionId":"%s"},
                  {"preguntaId":"%s","valorTexto":"Atención cordial"}
                ]}
                """.formatted(preguntaEscala.getId(), preguntaOpcion.getId(), opcionSi.getId(), preguntaTexto.getId());

        mockMvc.perform(post("/encuestas/{id}/respuestas", encuestaCreadaId)
                        .contentType(APPLICATION_JSON)
                        .content(lote))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.encuestaId").value(encuestaCreadaId.toString()))
                .andExpect(jsonPath("$.respuestas", hasSize(3)))
                .andExpect(jsonPath("$.respuestas[0].observacion").value("Debe mejorar"))
                .andExpect(jsonPath("$.respuestas[1].opcionId").value(opcionSi.getId().toString()));

        assertEquals(3, respuestaRepository.countByEncuesta_Id(encuestaCreadaId));
        assertEquals(EstadoEncuesta.BORRADOR, encuestaRepository.findById(encuestaCreadaId).orElseThrow().getEstado());
    }

    @Test
    void noPersisteNingunaRespuestaSiUnaDelLoteEsInvalida() throws Exception {
        var lote = """
                {"respuestas":[
                  {"preguntaId":"%s","valorNumerico":4},
                  {"preguntaId":"%s","valorTexto":" "}
                ]}
                """.formatted(preguntaEscala.getId(), preguntaTexto.getId());

        mockMvc.perform(post("/encuestas/{id}/respuestas", encuesta.getId())
                        .contentType(APPLICATION_JSON)
                        .content(lote))
                .andExpect(status().isBadRequest());

        assertEquals(0, respuestaRepository.countByEncuesta_Id(encuesta.getId()));
    }

    @Test
    void exigeObservacionParaCalificacionBaja() throws Exception {
        var lote = respuestaNumerica(preguntaEscala.getId(), 2);

        mockMvc.perform(post("/encuestas/{id}/respuestas", encuesta.getId())
                        .contentType(APPLICATION_JSON)
                        .content(lote))
                .andExpect(status().isBadRequest());

        assertEquals(0, respuestaRepository.countByEncuesta_Id(encuesta.getId()));
    }

    @Test
    void rechazaValoresFueraDelRangoDeLaEscala() throws Exception {
        for (int valor : List.of(0, 6)) {
            mockMvc.perform(post("/encuestas/{id}/respuestas", encuesta.getId())
                            .contentType(APPLICATION_JSON)
                            .content(respuestaNumerica(preguntaEscala.getId(), valor)))
                    .andExpect(status().isBadRequest());
        }

        assertEquals(0, respuestaRepository.countByEncuesta_Id(encuesta.getId()));
    }

    @Test
    void rechazaOpcionDeUnaPreguntaDiferente() throws Exception {
        var lote = """
                {"respuestas":[{"preguntaId":"%s","opcionId":"%s"}]}
                """.formatted(preguntaOpcion.getId(), opcionDeOtraPregunta.getId());

        mockMvc.perform(post("/encuestas/{id}/respuestas", encuesta.getId())
                        .contentType(APPLICATION_JSON)
                        .content(lote))
                .andExpect(status().isBadRequest());

        assertEquals(0, respuestaRepository.countByEncuesta_Id(encuesta.getId()));
    }

    @Test
    void rechazaOpcionInactiva() throws Exception {
        var lote = """
                {"respuestas":[{"preguntaId":"%s","opcionId":"%s"}]}
                """.formatted(preguntaOpcion.getId(), opcionInactiva.getId());

        mockMvc.perform(post("/encuestas/{id}/respuestas", encuesta.getId())
                        .contentType(APPLICATION_JSON)
                        .content(lote))
                .andExpect(status().isBadRequest());

        assertEquals(0, respuestaRepository.countByEncuesta_Id(encuesta.getId()));
    }

    @Test
    void rechazaPreguntasInactivasOPertenecientesAOtroTipo() throws Exception {
        for (Pregunta pregunta : List.of(preguntaInactiva, preguntaDeOtroTipo)) {
            mockMvc.perform(post("/encuestas/{id}/respuestas", encuesta.getId())
                            .contentType(APPLICATION_JSON)
                            .content(respuestaNumerica(pregunta.getId(), 4)))
                    .andExpect(status().isBadRequest());
        }

        assertEquals(0, respuestaRepository.countByEncuesta_Id(encuesta.getId()));
    }

    @Test
    void rechazaPreguntasDuplicadasEnElMismoLote() throws Exception {
        var lote = """
                {"respuestas":[
                  {"preguntaId":"%s","valorNumerico":4},
                  {"preguntaId":"%s","valorNumerico":5}
                ]}
                """.formatted(preguntaEscala.getId(), preguntaEscala.getId());

        mockMvc.perform(post("/encuestas/{id}/respuestas", encuesta.getId())
                        .contentType(APPLICATION_JSON)
                        .content(lote))
                .andExpect(status().isConflict());

        assertEquals(0, respuestaRepository.countByEncuesta_Id(encuesta.getId()));
    }

    @Test
    void rechazaSegundaRespuestaParaUnaPreguntaYaRespondida() throws Exception {
        var lote = respuestaNumerica(preguntaEscala.getId(), 4);
        mockMvc.perform(post("/encuestas/{id}/respuestas", encuesta.getId())
                        .contentType(APPLICATION_JSON)
                        .content(lote))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/encuestas/{id}/respuestas", encuesta.getId())
                        .contentType(APPLICATION_JSON)
                        .content(lote))
                .andExpect(status().isConflict());

        assertEquals(1, respuestaRepository.countByEncuesta_Id(encuesta.getId()));
    }

    @Test
    void opcionesSoloDevuelveOpcionesActivasEnOrden() throws Exception {
        mockMvc.perform(get("/preguntas/{id}/opciones", preguntaOpcion.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].codigo").value("SI"))
                .andExpect(jsonPath("$[1].codigo").value("NO"));
    }

    @Test
    void noPermiteGuardarRespuestasEnEncuestaCompletada() throws Exception {
        encuesta.setEstado(EstadoEncuesta.COMPLETADA);
        encuestaRepository.saveAndFlush(encuesta);

        mockMvc.perform(post("/encuestas/{id}/respuestas", encuesta.getId())
                        .contentType(APPLICATION_JSON)
                        .content(respuestaNumerica(preguntaEscala.getId(), 4)))
                .andExpect(status().isConflict());

        assertEquals(0, respuestaRepository.countByEncuesta_Id(encuesta.getId()));
    }

    private Pregunta crearPregunta(String sufijo, TipoRespuesta tipoRespuesta, boolean requiereObservacion) {
        return crearPregunta(encuestaTipo, sufijo, tipoRespuesta, requiereObservacion);
    }

    private Pregunta crearPregunta(EncuestaTipo tipo, String sufijo, TipoRespuesta tipoRespuesta, boolean requiereObservacion) {
        var pregunta = new Pregunta();
        pregunta.setEncuestaTipo(tipo);
        pregunta.setNumero("P" + (preguntaRepository.count() + 1));
        pregunta.setCodigo("P_" + UUID.randomUUID());
        pregunta.setEnunciado("Pregunta " + sufijo);
        pregunta.setTipoRespuesta(tipoRespuesta);
        pregunta.setObligatoria(false);
        pregunta.setRequiereObservacionBaja(requiereObservacion);
        pregunta.setOrden((short) (preguntaRepository.count() + 1));
        return preguntaRepository.saveAndFlush(pregunta);
    }

    private OpcionRespuesta crearOpcion(Pregunta pregunta, String codigo, String etiqueta, short orden, boolean activa) {
        var opcion = new OpcionRespuesta();
        opcion.setPregunta(pregunta);
        opcion.setCodigo(codigo);
        opcion.setEtiqueta(etiqueta);
        opcion.setOrden(orden);
        opcion.setActiva(activa);
        return opcionRespuestaRepository.saveAndFlush(opcion);
    }

    private String respuestaNumerica(UUID preguntaId, int valor) {
        return """
                {"respuestas":[{"preguntaId":"%s","valorNumerico":%d}]}
                """.formatted(preguntaId, valor);
    }

    private UUID extraerUuid(String body, String property) {
        Matcher matcher = Pattern.compile("\"" + property + "\":\"([^\"]+)\"").matcher(body);
        if (!matcher.find()) {
            throw new IllegalStateException("No se encontró el UUID " + property + " en la respuesta");
        }
        return UUID.fromString(matcher.group(1));
    }
}