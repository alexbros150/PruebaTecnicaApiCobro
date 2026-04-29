package com.lagiron.cobroapi.controller;

import com.lagiron.cobroapi.dto.CobroRequest;
import com.lagiron.cobroapi.dto.CobroResponse;
import com.lagiron.cobroapi.dto.ProcesarLoteRequest;
import com.lagiron.cobroapi.dto.ProcesarLoteResponse;
import com.lagiron.cobroapi.service.CobroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cobros")
@RequiredArgsConstructor
public class CobroController {

    private final CobroService cobroService;

    @PostMapping
    public ResponseEntity<CobroResponse> registrarCobro(@Valid @RequestBody CobroRequest request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(cobroService.registrarCobro(request));
    }

    @PostMapping("/{id}/procesar")
    public ResponseEntity<CobroResponse> procesarCobro(@PathVariable Long id) {
        return ResponseEntity.ok(cobroService.procesarCobro(id));
    }

    @PostMapping("/lotes/procesar")
    public ResponseEntity<ProcesarLoteResponse> procesarLote(
            @Valid @RequestBody ProcesarLoteRequest request) {
        return ResponseEntity.ok(cobroService.procesarLote(request));
    }
}