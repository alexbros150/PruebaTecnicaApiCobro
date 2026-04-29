package com.lagiron.cobroapi.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProcesarLoteRequest {

    @NotEmpty(message = "Debe enviar al menos un ID de cobro")
    private List<Long> ids;
}