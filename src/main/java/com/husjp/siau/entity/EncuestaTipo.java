package com.husjp.siau.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa la configuración o definición de un tipo de encuesta.
 *
 * No representa una encuesta diligenciada por un usuario, sino el catálogo
 * que permite definir qué encuestas existen en el sistema.
 *
 * Ejemplo: Encuesta de Satisfacción del Usuario Beneficiario de la
 * Prestación del Servicio.
 */
@Entity
@Table(name = "encuestas_tipo")
@Getter
@Setter
@NoArgsConstructor
public class EncuestaTipo {

    /**
     * Identificador único del tipo de encuesta.
     *
     * Es la clave primaria de la tabla y PostgreSQL genera su valor
     * automáticamente mediante una columna IDENTITY.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Código único que identifica funcionalmente el tipo de encuesta.
     *
     * Se utiliza como identificador estable para reconocer la encuesta
     * desde el código de la aplicación, integraciones o procesos internos.
     *
     * Ejemplo: SATISFACCION_USUARIO.
     *
     * No debe repetirse entre los tipos de encuesta.
     */
    @Column(nullable = false, unique = true, length = 50)
    private String codigo;

    /**
     * Nombre descriptivo del tipo de encuesta.
     *
     * Es el nombre que puede mostrarse en la interfaz de usuario
     * para identificar la encuesta.
     *
     * Ejemplo: Encuesta de Satisfacción del Usuario Beneficiario
     * de la Prestación del Servicio.
     */
    @Column(nullable = false, length = 150)
    private String nombre;

    /**
     * Descripción general del tipo de encuesta.
     *
     * Permite documentar su finalidad, contexto o información adicional.
     * Es un campo opcional y admite textos extensos.
     */
    @Column(columnDefinition = "text")
    private String descripcion;

    /**
     * Indica si el tipo de encuesta está habilitado para utilizarse.
     *
     * TRUE: el tipo de encuesta está activo.
     * FALSE: el tipo de encuesta está inactivo.
     *
     * Permite deshabilitar una encuesta sin eliminar su configuración
     * ni afectar los registros históricos asociados.
     *
     * Por defecto, los nuevos tipos de encuesta están activos.
     */
    @Column(nullable = false)
    private Boolean activo = true;

    /**
     * Fecha y hora en que se creó el registro.
     *
     * Hibernate asigna este valor automáticamente al insertar
     * la entidad. No debe modificarse posteriormente.
     *
     * OffsetDateTime permite conservar el desplazamiento UTC
     * asociado al instante registrado.
     */
    @CreationTimestamp
    @Column(name = "creado_en", nullable = false, updatable = false)
    private OffsetDateTime creadoEn;

    /**
     * Fecha y hora de la última modificación del registro.
     *
     * Permanece en NULL mientras el registro no haya sido actualizado.
     * Se asigna automáticamente mediante el método antesDeActualizar().
     *
     * Se utiliza para auditoría y seguimiento de modificaciones.
     */
    @Column(name = "actualizado_en", nullable = true)
    private OffsetDateTime actualizadoEn;

    /**
     * Preguntas que pertenecen a este tipo de encuesta.
     *
     * Relación uno a muchos:
     * Un tipo de encuesta puede tener múltiples preguntas.
     *
     * La relación es administrada por el atributo encuestaTipo
     * de la entidad Pregunta.
     */
    @OneToMany(mappedBy = "encuestaTipo")
    private List<Pregunta> preguntas = new ArrayList<>();

    /**
     * Asociaciones entre este tipo de encuesta y los servicios hospitalarios.
     *
     * Relación uno a muchos:
     * Un tipo de encuesta puede estar asociado a varios servicios
     * mediante la entidad intermedia ServicioEncuestaTipo.
     *
     * Esto permite reutilizar un mismo tipo de encuesta en diferentes
     * servicios hospitalarios.
     */
    @OneToMany(mappedBy = "encuestaTipo")
    private List<ServicioEncuestaTipo> serviciosEncuestas = new ArrayList<>();

    /**
     * Se ejecuta automáticamente antes de actualizar el registro.
     *
     * Asigna la fecha y hora de la modificación más reciente.
     * No se ejecuta durante la inserción inicial.
     */
    @PreUpdate
    public void antesDeActualizar() {
        this.actualizadoEn = OffsetDateTime.now();
    }
}
