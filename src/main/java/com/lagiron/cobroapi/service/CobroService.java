package com.lagiron.cobroapi.service;

import com.lagiron.cobroapi.dto.CobroRequest;
import com.lagiron.cobroapi.dto.CobroResponse;
import com.lagiron.cobroapi.dto.ProcesarLoteRequest;
import com.lagiron.cobroapi.dto.ProcesarLoteResponse;
import com.lagiron.cobroapi.entity.Cliente;
import com.lagiron.cobroapi.entity.Cobro;
import com.lagiron.cobroapi.entity.EstadoCobro;
import com.lagiron.cobroapi.exception.BusinessException;
import com.lagiron.cobroapi.repository.ClienteRepository;
import com.lagiron.cobroapi.repository.CobroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CobroService {

    private static final BigDecimal LIMITE_PROCESADO = new BigDecimal("1000");

    private final CobroRepository cobroRepository;
    private final ClienteRepository clienteRepository;
    private final AuditoriaService auditoriaService;

    @Transactional
    public CobroResponse registrarCobro(CobroRequest request) {
        Cliente cliente = clienteRepository.findById(request.getClienteId())
                .orElseThrow(() -> new BusinessException("El cliente indicado no existe"));

        Cobro cobro = Cobro.builder()
                .cliente(cliente)
                .monto(request.getMonto())
                .moneda(request.getMoneda().trim().toUpperCase())
                .estado(EstadoCobro.PENDIENTE)
                .referenciaExterna(request.getReferenciaExterna())
                .build();

        return toResponse(cobroRepository.save(cobro));
    }

    @Transactional
    public CobroResponse procesarCobro(Long id) {
        Cobro cobro = cobroRepository.findById(id)
                .orElseThrow(() -> new BusinessException("El cobro indicado no existe"));

        if (cobro.getEstado() != EstadoCobro.PENDIENTE) {
            return toResponse(cobro);
        }

        EstadoCobro estadoFinal = calcularEstado(cobro.getMonto());
        cobro.setEstado(estadoFinal);
        cobro.setFechaProceso(java.time.LocalDateTime.now());

        Cobro actualizado = cobroRepository.save(cobro);

        auditoriaService.registrar(
                "COBRO_PROCESADO",
                "Cobro ID " + actualizado.getId()
                        + " procesado con estado " + actualizado.getEstado()
                        + ", monto=" + actualizado.getMonto(),
                "SYSTEM"
        );

        return toResponse(actualizado);
    }

    @Transactional
    public ProcesarLoteResponse procesarLote(ProcesarLoteRequest request) {
        int procesados = 0;
        int fallidos = 0;
        int omitidos = 0;
        int noEncontrados = 0;

        for (Long id : request.getIds()) {
            var optionalCobro = cobroRepository.findById(id);

            if (optionalCobro.isEmpty()) {
                noEncontrados++;
                continue;
            }

            Cobro cobro = optionalCobro.get();

            if (cobro.getEstado() != EstadoCobro.PENDIENTE) {
                omitidos++;
                continue;
            }

            EstadoCobro estadoFinal = calcularEstado(cobro.getMonto());
            cobro.setEstado(estadoFinal);
            cobro.setFechaProceso(java.time.LocalDateTime.now());
            cobroRepository.save(cobro);

            if (estadoFinal == EstadoCobro.PROCESADO) {
                procesados++;
            } else {
                fallidos++;
            }
        }

        auditoriaService.registrar(
                "LOTE_COBROS_PROCESADO",
                "Total=" + request.getIds().size()
                        + ", procesados=" + procesados
                        + ", fallidos=" + fallidos
                        + ", omitidos=" + omitidos
                        + ", noEncontrados=" + noEncontrados,
                "SYSTEM"
        );

        return ProcesarLoteResponse.builder()
                .total(request.getIds().size())
                .procesados(procesados)
                .fallidos(fallidos)
                .omitidos(omitidos)
                .noEncontrados(noEncontrados)
                .build();
    }

    private EstadoCobro calcularEstado(BigDecimal monto) {
        return monto.compareTo(LIMITE_PROCESADO) <= 0
                ? EstadoCobro.PROCESADO
                : EstadoCobro.FALLIDO;
    }

    private CobroResponse toResponse(Cobro cobro) {
        return CobroResponse.builder()
                .id(cobro.getId())
                .clienteId(cobro.getCliente().getId())
                .monto(cobro.getMonto())
                .moneda(cobro.getMoneda())
                .estado(cobro.getEstado())
                .fechaCreacion(cobro.getFechaCreacion())
                .fechaProceso(cobro.getFechaProceso())
                .referenciaExterna(cobro.getReferenciaExterna())
                .build();
    }

     @Transactional(readOnly = true)
public List<CobroResponse> obtenerCobrosPorCliente(
        Long clienteId,
        EstadoCobro estado,
        LocalDateTime desde,
        LocalDateTime hasta) {

    if (!clienteRepository.existsById(clienteId)) {
        throw new BusinessException("El cliente indicado no existe");
    }

    LocalDateTime fechaDesde = desde != null ? desde : LocalDateTime.of(1900, 1, 1, 0, 0);
    LocalDateTime fechaHasta = hasta != null ? hasta : LocalDateTime.now();

    List<Cobro> cobros;

    if (estado != null) {
        cobros = cobroRepository.findByClienteIdAndEstadoAndFechaCreacionBetween(
                clienteId, estado, fechaDesde, fechaHasta
        );
    } else {
        cobros = cobroRepository.findByClienteIdAndFechaCreacionBetween(
                clienteId, fechaDesde, fechaHasta
        );
    }

    return cobros.stream()
            .map(this::toResponse)
            .toList();
}
   
}