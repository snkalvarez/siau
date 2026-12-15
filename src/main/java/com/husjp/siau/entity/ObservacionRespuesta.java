package com.husjp.siau.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "observaciones_respuesta")
@Getter
@Setter
@NoArgsConstructor
public class ObservacionRespuesta {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "respuesta_id",
            nullable = false,
            unique = true,
            foreignKey = @ForeignKey(name = "fk_observaciones_respuesta_respuestas")
    )
    private Respuesta respuesta;

    @Column(nullable = false, columnDefinition = "text")
    private String motivo;

    @CreationTimestamp
    @Column(name = "creada_en", nullable = false, updatable = false)
    private OffsetDateTime creadaEn;
}