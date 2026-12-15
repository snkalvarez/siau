package com.husjp.siau.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Representa los servicios ofrecidos por el hospital.
 *
 * Permite identificar los servicios institucionales y establecer
 * su relación con los tipos de encuestas que pueden aplicarse
 * en cada uno de ellos.
 */
@Entity
@Table(name = "servicios")
@Getter
@Setter
@NoArgsConstructor
public class Servicio {

    /**
     * Identificador único del servicio.
     * Se genera automáticamente al registrar un nuevo servicio.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Nombre del servicio hospitalario.
     * Es obligatorio, único y admite una longitud máxima de 150 caracteres.
     */
    @Column(nullable = false, unique = true, length = 150)
    private String nombre;

    /**
     * Descripción adicional del servicio hospitalario.
     * Es opcional y permite almacenar texto de longitud variable.
     */
    @Column(columnDefinition = "text")
    private String descripcion;

    /**
     * Indica si el servicio se encuentra activo y disponible para su utilización.
     * Su valor inicial es true.
     */
    @Column(nullable = false)
    private Boolean activo = true;

    /**
     * Relación con los tipos de encuestas configurados para el servicio.
     * Un servicio puede tener asociados varios tipos de encuestas.
     * La relación se establece mediante el atributo servicio de la entidad
     * ServicioEncuestaTipo.
     */
    @OneToMany(mappedBy = "servicio")
    private List<ServicioEncuestaTipo> encuestasConfiguradas = new ArrayList<>();
}