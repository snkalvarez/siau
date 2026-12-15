
package com.husjp.siau.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Entidad que representa la respuesta registrada para una pregunta
 * dentro de una encuesta diligenciada por un usuario.
 *
 * Permite almacenar respuestas numéricas, opciones seleccionadas
 * o valores de texto, dependiendo del tipo de pregunta.
 *
 * Cada pregunta solamente puede tener una respuesta por encuesta.
 * Cuando una respuesta requiere una observación adicional,
 * puede asociarse con un registro de observación.
 *
 * @author
 * @version 1.0
 */
@Entity
@Table(
        name = "respuestas",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_respuesta_encuesta_pregunta",
                        columnNames = {"encuesta_id", "pregunta_id"}
                )
        },
        indexes = {
                @Index(name = "idx_respuesta_pregunta", columnList = "pregunta_id"),
                @Index(name = "idx_respuesta_opcion", columnList = "opcion_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
public class Respuesta {

    /**
     * Identificador único de la respuesta.
     *
     * Se genera automáticamente al insertar el registro.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Encuesta a la que pertenece la respuesta.
     *
     * Relación muchos a uno: una encuesta puede contener
     * múltiples respuestas, mientras que cada respuesta
     * pertenece a una única encuesta.
     *
     * La relación se carga de forma diferida.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "encuesta_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_respuestas_encuestas")
    )
    private Encuesta encuesta;

    /**
     * Pregunta a la que corresponde la respuesta registrada.
     *
     * Relación muchos a uno: una pregunta puede tener respuestas
     * en diferentes encuestas, pero cada respuesta corresponde
     * a una única pregunta.
     *
     * La relación se carga de forma diferida.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "pregunta_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_respuestas_preguntas")
    )
    private Pregunta pregunta;

    /**
     * Valor numérico registrado como respuesta.
     *
     * Se utiliza principalmente para preguntas con escalas
     * de calificación, como las escalas de 1 a 5 o de 1 a 10.
     *
     * Puede permanecer NULL cuando la respuesta se registra
     * mediante una opción sin equivalencia numérica o mediante texto.
     */
    @Column(name = "valor_numerico")
    private Short valorNumerico;

    /**
     * Opción seleccionada por el usuario para responder la pregunta.
     *
     * Relación muchos a uno: una opción de respuesta puede ser
     * seleccionada en diferentes respuestas, pero cada respuesta
     * puede tener como máximo una opción asociada.
     *
     * Es opcional porque no todas las preguntas utilizan opciones
     * predefinidas.
     *
     * La relación se carga de forma diferida.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "opcion_id",
            foreignKey = @ForeignKey(name = "fk_respuestas_opciones_respuesta")
    )
    private OpcionRespuesta opcion;

    /**
     * Valor de texto registrado por el usuario.
     *
     * Se utiliza principalmente para preguntas abiertas en las
     * que el usuario escribe libremente su respuesta.
     *
     * Se almacena como tipo TEXT en la base de datos y puede
     * permanecer NULL cuando la respuesta corresponde a una
     * opción predefinida o a un valor numérico.
     */
    @Column(name = "valor_texto", columnDefinition = "text")
    private String valorTexto;

    /**
     * Fecha y hora en que se registró la respuesta.
     *
     * Se asigna automáticamente al insertar el registro
     * y no puede modificarse posteriormente.
     *
     * Se almacena con información de zona horaria.
     */
    @CreationTimestamp
    @Column(name = "respondida_en", nullable = false, updatable = false)
    private OffsetDateTime respondidaEn;

    /**
     * Observación adicional asociada a la respuesta.
     *
     * Relación uno a uno: una respuesta puede tener como máximo
     * una observación adicional.
     *
     * Permite registrar el motivo o la explicación del usuario
     * cuando una respuesta requiere observación, por ejemplo,
     * en calificaciones bajas.
     *
     * Las operaciones de persistencia y eliminación se propagan
     * desde la respuesta hacia la observación.
     *
     * Si se elimina la respuesta, también se elimina su observación
     * asociada debido a orphanRemoval.
     */
    @OneToOne(
            mappedBy = "respuesta",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private ObservacionRespuesta observacion;
}
