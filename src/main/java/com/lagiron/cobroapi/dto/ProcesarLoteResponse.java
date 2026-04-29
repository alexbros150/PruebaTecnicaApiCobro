package com.lagiron.cobroapi.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ProcesarLoteResponse {

    private int total;
    private int procesados;
    private int fallidos;
    private int omitidos;
    private int noEncontrados;
}