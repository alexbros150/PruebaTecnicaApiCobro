package com.lagiron.cobroapi.repository;

import com.lagiron.cobroapi.entity.Cobro;
import com.lagiron.cobroapi.entity.EstadoCobro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface CobroRepository extends JpaRepository<Cobro, Long> {

    List<Cobro> findByClienteId(Long clienteId);

    List<Cobro> findByClienteIdAndEstado(Long clienteId, EstadoCobro estado);

    List<Cobro> findByClienteIdAndFechaCreacionBetween(
            Long clienteId,
            LocalDateTime desde,
            LocalDateTime hasta
    );

    List<Cobro> findByClienteIdAndEstadoAndFechaCreacionBetween(
            Long clienteId,
            EstadoCobro estado,
            LocalDateTime desde,
            LocalDateTime hasta
    );
}