package com.lagiron.cobroapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClienteRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 150, message = "El nombre no debe superar 150 caracteres")
    private String nombre;

    @NotBlank(message = "El DPI es obligatorio")
    @Size(max = 20, message = "El DPI no debe superar 20 caracteres")
    private String dpi;

    @Email(message = "El email no tiene un formato válido")
    @Size(max = 150, message = "El email no debe superar 150 caracteres")
    private String email;

    @Size(max = 25, message = "El teléfono no debe superar 25 caracteres")
    private String telefono;
}