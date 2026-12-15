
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
 * Entidad que representa la configuración de un tipo de encuesta
 * asociado a un servicio hospitalario.
 *
 * Permite establecer qué tipos de encuestas están disponibles
 * para cada servicio del hospital. Además, permite habilitar
 * o deshabilitar esta configuración sin eliminarla, conservando
 * el historial de las encuestas previamente realizadas.
 *
 * Una misma combinación de servicio y tipo de encuesta
 * solamente puede registrarse una vez.
 *
 * @author
 * @version 1.0
 */
@Entity
@Table(
        name = "servicios_encuestas_tipo",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_servicio_encuesta_tipo",
                        columnNames = {"servicio_id", "encuesta_tipo_id"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
public class ServicioEncuestaTipo {

    /**
     * Identificador único de la configuración del servicio
     * con el tipo de encuesta.* Se genera automáticamente al insertar el registro.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Servicio hospitalario al que se habilita el tipo de encuesta.* Relación muchos a uno: un servicio puede tener configurados
     * varios tipos de encuesta.* La relación se carga de forma diferida para evitar consultar
     * el servicio cuando no sea necesario.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "servicio_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_servicios_encuestas_tipo_servicios")
    )
    private Servicio servicio;

    /**
     * Tipo de encuesta que se habilita para el servicio.* Relación muchos a uno: un tipo de encuesta puede estar
     * configurado en varios servicios hospitalarios.* La relación se carga de forma diferida para evitar consultar
     * el tipo de encuesta cuando no sea necesario.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "encuesta_tipo_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_servicios_encuestas_tipo_encuestas_tipo")
    )
    private EncuestaTipo encuestaTipo;

    /**
     * Indica si la configuración está habilitada.* Cuando es true, el tipo de encuesta está disponible
     * para ser aplicado en el servicio correspondiente.* Cuando es false, se deshabilita la aplicación de nuevas
     * encuestas en ese servicio, sin eliminar la configuración
     * ni las encuestas que ya fueron registradas.* Por defecto, la configuración se crea habilitada.
     */
    @Column(nullable = false)
    private Boolean activo = true;

    /**
     * Fecha y hora en que se creó la configuración
     * del servicio con el tipo de encuesta.* Se asigna automáticamente al insertar el registro
     * y no puede modificarse posteriormente.* Se almacena con información de zona horaria.
     */
    @CreationTimestamp
    @Column(name = "creado_en", nullable = false, updatable = false)
    private OffsetDateTime creadoEn;

    /**
     * Lista de encuestas individuales registradas utilizando
     * esta configuración de servicio y tipo de encuesta.* Relación uno a muchos: una configuración puede estar
     * asociada a múltiples encuestas diligenciadas.* La relación es administrada por el atributo
     * servicioEncuestaTipo de la entidad Encuesta.
     */
    @OneToMany(mappedBy = "servicioEncuestaTipo")
    private List<Encuesta> encuestas = new ArrayList<>();
}
