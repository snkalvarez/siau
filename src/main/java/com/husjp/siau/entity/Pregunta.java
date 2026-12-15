package com.husjp.siau.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa una pregunta configurada dentro de un tipo de encuesta.
 *
 * Cada pregunta pertenece a un tipo de encuesta y define su enunciado,
 * tipo de respuesta, obligatoriedad, orden de presentación y reglas
 * adicionales de validación.
 *
 * Ejemplo:
 * ¿Cómo califica el trato recibido por parte del personal médico?
 */
@Entity
@Table(
        name = "preguntas",
        uniqueConstraints = {
                /**
                 * Evita que se repita el código de una pregunta dentro
                 * del mismo tipo de encuesta.
                 */
                @UniqueConstraint(
                        name = "uk_pregunta_codigo",
                        columnNames = {"encuesta_tipo_id", "codigo"}
                ),

                /**
                 * Evita que se repita el número de una pregunta dentro
                 * del mismo tipo de encuesta.
                 */
                @UniqueConstraint(
                        name = "uk_pregunta_numero",
                        columnNames = {"encuesta_tipo_id", "numero"}
                ),

                /**
                 * Evita que dos preguntas del mismo tipo de encuesta
                 * tengan el mismo orden de presentación.
                 */
                @UniqueConstraint(
                        name = "uk_pregunta_orden",
                        columnNames = {"encuesta_tipo_id", "orden"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
public class Pregunta {

    /**
     * Identificador único de la pregunta.
     * Es la clave primaria de la tabla y PostgreSQL genera
     * automáticamente su valor mediante una columna IDENTITY.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Tipo de encuesta al que pertenece esta pregunta.
     * Relación muchos a uno:
     * Muchas preguntas pueden pertenecer a un mismo tipo de encuesta.
     * La relación se establece mediante la columna encuesta_tipo_id.
     * FetchType.LAZY permite cargar la información del tipo de encuesta
     * únicamente cuando sea necesaria.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "encuesta_tipo_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_preguntas_encuestas_tipo")
    )
    private EncuestaTipo encuestaTipo;

    /**
     * Número identificador de la pregunta dentro del cuestionario.
     * Permite conservar la numeración que se presenta al usuario.
     * Se almacena como texto para permitir numeraciones como:
     * 1, 2, 3, 13a, 13b.
     * No puede repetirse dentro del mismo tipo de encuesta.
     */
    @Column(nullable = false, length = 10)
    private String numero;

    /**
     * Código funcional único de la pregunta dentro del tipo de encuesta.
     * Se utiliza para identificar la pregunta desde el código
     * de la aplicación, integraciones o procesos de consulta.
     * Ejemplo: TRATO_PERSONAL_MEDICO.
     * No puede repetirse dentro del mismo tipo de encuesta.
     */
    @Column(nullable = false, length = 50)
    private String codigo;

    /**
     * Texto completo del enunciado que se presenta al usuario.
     * Permite almacenar preguntas extensas.
     * Es obligatorio para cada pregunta.
     */
    @Column(nullable = false, columnDefinition = "text")
    private String enunciado;

    /**
     * Define la modalidad de respuesta que debe proporcionar el usuario.
     * Se almacena como texto utilizando el nombre de la constante
     * del enum TipoRespuesta.
     * Ejemplos conceptuales:
     * ESCALA_NUMERICA, OPCION_UNICA, TEXTO_LIBRE.
     * Los valores válidos dependen de las constantes definidas
     * en la enumeración TipoRespuesta.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_respuesta", nullable = false, length = 20)
    private TipoRespuesta tipoRespuesta;

    /**
     * Indica si el usuario está obligado a responder la pregunta.
     * TRUE: la respuesta es obligatoria.
     * FALSE: la pregunta puede dejarse sin responder.
     * Por defecto, las preguntas son obligatorias.
     */
    @Column(nullable = false)
    private Boolean obligatoria = true;

    /**
     * Indica si se debe solicitar una observación adicional
     * cuando la respuesta corresponde a una calificación baja.
     * Para las preguntas de escala configuradas con esta regla,
     * el sistema debe exigir una observación cuando la calificación
     * esté entre 1 y 3.
     * TRUE: requiere observación ante una calificación baja.
     * FALSE: no aplica esta validación.
     * La validación efectiva se debe implementar en la lógica
     * de negocio del backend.
     */
    @Column(name = "requiere_observacion_baja", nullable = false)
    private Boolean requiereObservacionBaja = false;

    /**
     * Posición en la que se presenta la pregunta dentro del cuestionario.
     * Permite controlar el orden de visualización independientemente
     * del número que aparece en el enunciado.
     * No puede repetirse dentro del mismo tipo de encuesta.
     */
    @Column(nullable = false)
    private Short orden;

    /**
     * Indica si la pregunta está habilitada para su utilización.
     * TRUE: la pregunta está activa y puede presentarse al usuario.
     * FALSE: la pregunta está deshabilitada.
     * Permite retirar preguntas del cuestionario sin eliminarlas
     * ni afectar las respuestas históricas.
     * Por defecto, las preguntas están activas.
     */
    @Column(nullable = false)
    private Boolean activa = true;

    /**
     * Fecha y hora de creación del registro.
     * Hibernate asigna automáticamente este valor al insertar
     * la pregunta. No puede modificarse posteriormente.
     */
    @CreationTimestamp
    @Column(name = "creado_en", nullable = false, updatable = false)
    private OffsetDateTime creadoEn;

    /**
     * Fecha y hora de la última modificación de la pregunta.
     * Permanece en NULL hasta que se actualiza el registro.
     * Se asigna automáticamente mediante el método antesDeActualizar().
     */
    @Column(name = "actualizado_en", nullable = true)
    private OffsetDateTime actualizadoEn;

    /**
     * Opciones de respuesta configuradas para esta pregunta.
     * Relación uno a muchos:
     * Una pregunta puede tener varias opciones de respuesta.* Ejemplo: pregunta de tipo OPCION_UNICA con las opciones
     * Sí y No.* La relación es administrada por el atributo pregunta
     * de la entidad OpcionRespuesta.
     */
    @OneToMany(mappedBy = "pregunta")
    private List<OpcionRespuesta> opciones = new ArrayList<>();

    /**
     * Respuestas registradas para esta pregunta.* Relación uno a muchos:
     * Una pregunta puede tener muchas respuestas, provenientes
     * de diferentes encuestas diligenciadas por los usuarios.* La relación es administrada por el atributo pregunta
     * de la entidad Respuesta.
     */
    @OneToMany(mappedBy = "pregunta")
    private List<Respuesta> respuestas = new ArrayList<>();

    /**
     * Se ejecuta automáticamente antes de actualizar la pregunta.* Registra la fecha y hora de la última modificación.
     * No se ejecuta durante la inserción inicial.
     */
    @PreUpdate
    public void antesDeActualizar() {
        this.actualizadoEn = OffsetDateTime.now();
    }
}
