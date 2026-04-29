package com.lagiron.cobroapi.dto;

import com.lagiron.cobroapi.entity.EstadoCobro;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Builder
public class CobroResponse {

    private Long id;
    private Long clienteId;
    private BigDecimal monto;
    private String moneda;
    private EstadoCobro estado;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaProceso;
    private String referenciaExterna;
}