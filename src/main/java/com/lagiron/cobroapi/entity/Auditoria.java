package com.lagiron.cobroapi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "auditorias")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Auditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String evento;

    @Column(name = "resumen_payload", columnDefinition = "TEXT")
    private String resumenPayload;

    @Column(nullable = false)
    private LocalDateTime fecha;

    @Column(name = "usuario_sistema", nullable = false, length = 100)
    private String usuarioSistema;

    @PrePersist
    public void prePersist() {
        this.fecha = LocalDateTime.now();
    }
}