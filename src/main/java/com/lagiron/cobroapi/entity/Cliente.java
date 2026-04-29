package com.lagiron.cobroapi.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    name = "clientes",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_cliente_dpi", columnNames = "dpi")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(nullable = false, length = 20, unique = true)
    private String dpi;

    @Column(length = 150)
    private String email;

    @Column(length = 25)
    private String telefono;
}