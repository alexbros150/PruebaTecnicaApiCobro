package com.lagiron.cobroapi.service;

import com.lagiron.cobroapi.entity.Auditoria;
import com.lagiron.cobroapi.repository.AuditoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuditoriaService {

    private final AuditoriaRepository auditoriaRepository;

    public void registrar(String evento, String resumenPayload, String usuarioSistema) {
        Auditoria auditoria = Auditoria.builder()
                .evento(evento)
                .resumenPayload(resumenPayload)
                .usuarioSistema(usuarioSistema)
                .build();

        auditoriaRepository.save(auditoria);
    }
}