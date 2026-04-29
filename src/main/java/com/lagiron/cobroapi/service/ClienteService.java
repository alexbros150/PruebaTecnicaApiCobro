package com.lagiron.cobroapi.service;

import com.lagiron.cobroapi.dto.ClienteRequest;
import com.lagiron.cobroapi.dto.ClienteResponse;
import com.lagiron.cobroapi.dto.CobroResponse;
import com.lagiron.cobroapi.entity.Cliente;
import com.lagiron.cobroapi.entity.Cobro;
import com.lagiron.cobroapi.entity.EstadoCobro;
import com.lagiron.cobroapi.exception.BusinessException;
import com.lagiron.cobroapi.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    @Transactional
    public ClienteResponse crearCliente(ClienteRequest request) {

        if (clienteRepository.existsByDpi(request.getDpi())) {
            throw new BusinessException("Ya existe un cliente registrado con el DPI indicado");
        }

        Cliente cliente = Cliente.builder()
                .nombre(request.getNombre())
                .dpi(request.getDpi())
                .email(request.getEmail())
                .telefono(request.getTelefono())
                .build();

        Cliente clienteGuardado = clienteRepository.save(cliente);

        return ClienteResponse.builder()
                .id(clienteGuardado.getId())
                .nombre(clienteGuardado.getNombre())
                .dpi(clienteGuardado.getDpi())
                .email(clienteGuardado.getEmail())
                .telefono(clienteGuardado.getTelefono())
                .build();
    }

}