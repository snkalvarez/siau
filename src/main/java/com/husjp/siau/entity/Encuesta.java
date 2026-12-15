package com.husjp.siau.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Representa una encuesta individual diligenciada por un usuario
 * en uno de los servicios hospitalarios.
 *
 * Cada registro corresponde a una aplicación específica de un tipo
 * de encuesta asociado a un servicio.
 *
 * Almacena los datos generales de la encuesta y permite relacionar
 * las respuestas registradas por el usuario.
 */
@Entity
@Table(
        name = "encuestas",
        indexes = {
                /**
                 * Índice para optimizar las consultas de encuestas
                 * por servicio asociado y fecha de realización.
                 */
                @Index(
                        name = "idx_encuesta_servicio_fecha",
                        columnList = "servicio_encuesta_tipo_id, fecha"
                ),

                /**
                 * Índice para optimizar las consultas de encuestas
                 * según su estado.
                 */
                @Index(
                        name = "idx_encuesta_estado",
                        columnList = "estado"
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
public class Encuesta {

    /**
     * Identificador único de la encuesta.
     * Se genera automáticamente al registrar una nueva encuesta.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Relación con la configuración del tipo de encuesta
     * asociado al servicio hospitalario donde se realiza.
     *
     * Cada encuesta individual debe pertenecer obligatoriamente
     * a una configuración de servicio y tipo de encuesta.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "servicio_encuesta_tipo_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_encuestas_servicios_encuestas_tipo")
    )
    private ServicioEncuestaTipo servicioEncuestaTipo;

    /**
     * Fecha y hora en que se realiza la encuesta.
     *
     * Si no se proporciona un valor al crear el registro,
     * se asigna automáticamente la fecha y hora actuales.
     */
    @Column(nullable = false)
    private OffsetDateTime fecha;

    /**
     * Género del usuario que diligencia la encuesta.
     * Puede almacenar M (masculino) o F (femenino).
     * Es un campo opcional.
     */
    @Column(length = 1)
    private String genero;

    /**
     * Edad del usuario que diligencia la encuesta,
     * expresada en años.
     * Es un campo opcional.
     */
    private Short edad;

    /**
     * Estado actual de la encuesta.
     *
     * Se almacena el nombre de la constante del enum EstadoEncuesta.
     * Por defecto, una encuesta se crea en estado BORRADOR.
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private EstadoEncuesta estado = EstadoEncuesta.BORRADOR;

    /**
     * Fecha y hora en que se creó el registro de la encuesta.
     * Se asigna automáticamente al persistir la entidad por primera vez.
     */
    @CreationTimestamp
    @Column(name = "creada_en", nullable = false, updatable = false)
    private OffsetDateTime creadaEn;

    /**
     * Fecha y hora de la última modificación de la encuesta.
     *
     * Permanece NULL mientras el registro no haya sido actualizado.
     * Se establece automáticamente mediante el método antesDeActualizar.
     */
    @Column(name = "actualizada_en", nullable = true)
    private OffsetDateTime actualizadaEn;

    /**
     * Respuestas asociadas a la encuesta.
     *
     * Una encuesta puede contener múltiples respuestas, cada una
     * correspondiente a una pregunta del formulario.
     *
     * CascadeType.ALL permite propagar las operaciones de persistencia
     * y eliminación desde la encuesta hacia sus respuestas.
     *
     * orphanRemoval permite eliminar las respuestas que dejen
     * de estar asociadas a la encuesta.
     */
    @OneToMany(
            mappedBy = "encuesta",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Respuesta> respuestas = new ArrayList<>();

    /**
     * Asigna automáticamente la fecha y hora de realización
     * cuando se crea una encuesta, siempre que no se haya
     * proporcionado previamente.
     */
    @PrePersist
    protected void alCrear() {
        if (fecha == null) {
            fecha = OffsetDateTime.now();
        }
    }

    /**
     * Actualiza automáticamente la fecha y hora de modificación
     * cada vez que se actualiza una encuesta existente.
     */
    @PreUpdate
    protected void antesDeActualizar() {
        actualizadaEn = OffsetDateTime.now();
    }
}