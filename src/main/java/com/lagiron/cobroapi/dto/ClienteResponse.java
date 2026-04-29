package com.lagiron.cobroapi.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ClienteResponse {

    private Long id;
    private String nombre;
    private String dpi;
    private String email;
    private String telefono;
}