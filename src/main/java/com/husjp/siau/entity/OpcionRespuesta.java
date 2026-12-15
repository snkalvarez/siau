package com.husjp.siau.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

/**
 * Representa una opción de respuesta asociada a una pregunta
 * de un tipo de encuesta.
 *
 * Permite configurar las alternativas que el usuario puede seleccionar
 * al responder preguntas de selección única u otros tipos de preguntas
 * que utilicen opciones predefinidas.
 */
@Entity
@Table(
        name = "opciones_respuesta",
        uniqueConstraints = {
                /**
                 * Garantiza que no existan códigos duplicados
                 * dentro de las opciones de una misma pregunta.
                 */
                @UniqueConstraint(
                        name = "uk_opcion_codigo",
                        columnNames = {"pregunta_id", "codigo"}
                ),

                /**
                 * Garantiza que no existan posiciones duplicadas
                 * dentro de las opciones de una misma pregunta.
                 */
                @UniqueConstraint(
                        name = "uk_opcion_orden",
                        columnNames = {"pregunta_id", "orden"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
public class OpcionRespuesta {

    /**
     * Identificador único de la opción de respuesta.
     * Se genera automáticamente al registrar una nueva opción.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Pregunta a la que pertenece esta opción de respuesta.* Cada opción debe estar asociada obligatoriamente
     * a una pregunta existente.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "pregunta_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_opciones_respuesta_preguntas")
    )
    private Pregunta pregunta;

    /**
     * Código identificador de la opción de respuesta.* Es obligatorio y único dentro de las opciones
     * pertenecientes a una misma pregunta.
     */
    @Column(nullable = false, length = 50)
    private String codigo;

    /**
     * Texto descriptivo de la opción de respuesta
     * que se presenta al usuario en el formulario.* Es obligatorio y admite una longitud máxima de 200 caracteres.
     */
    @Column(nullable = false, length = 200)
    private String etiqueta;

    /**
     * Valor numérico asociado a la opción de respuesta,
     * cuando corresponde.* Es opcional y puede utilizarse para representar
     * equivalencias numéricas, por ejemplo:
     * Sí = 1 y No = 0.
     */
    @Column(name = "valor_numerico")
    private Short valorNumerico;

    /**
     * Posición en la que se presenta la opción
     * dentro de las alternativas de una pregunta.* Es obligatorio y único dentro de las opciones
     * pertenecientes a una misma pregunta.
     */
    @Column(nullable = false)
    private Short orden;

    /**
     * Indica si la opción de respuesta está habilitada
     * para ser utilizada en el formulario.* Su valor inicial es true.
     */
    @Column(nullable = false)
    private Boolean activa = true;
}