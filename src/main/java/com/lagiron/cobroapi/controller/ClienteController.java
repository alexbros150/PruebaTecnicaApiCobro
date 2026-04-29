package com.lagiron.cobroapi.controller;

import com.lagiron.cobroapi.dto.ClienteRequest;
import com.lagiron.cobroapi.dto.ClienteResponse;
import com.lagiron.cobroapi.dto.CobroResponse;
import com.lagiron.cobroapi.service.CobroService;
import com.lagiron.cobroapi.entity.EstadoCobro;
import com.lagiron.cobroapi.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;
    private final CobroService cobroService;

    @PostMapping
    public ResponseEntity<ClienteResponse> crearCliente(@Valid @RequestBody ClienteRequest request) {
        ClienteResponse response = clienteService.crearCliente(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

  @GetMapping("/{id}/cobros")
public ResponseEntity<List<CobroResponse>> obtenerCobros(
        @PathVariable Long id,
        @RequestParam(required = false) EstadoCobro estado,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime hasta) {

    return ResponseEntity.ok(
            cobroService.obtenerCobrosPorCliente(id, estado, desde, hasta)
    );
}

}