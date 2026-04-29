package com.lagiron.cobroapi.service;

import com.lagiron.cobroapi.dto.CobroRequest;
import com.lagiron.cobroapi.exception.BusinessException;
import com.lagiron.cobroapi.repository.ClienteRepository;
import com.lagiron.cobroapi.repository.CobroRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CobroServiceTest {

    @Mock
    private CobroRepository cobroRepository;

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private AuditoriaService auditoriaService;

    @InjectMocks
    private CobroService cobroService;

    @Test
    void debeFallarSiClienteNoExiste() {
        CobroRequest request = new CobroRequest();
        request.setClienteId(1L);
        request.setMonto(new BigDecimal("100.00"));
        request.setMoneda("GTQ");
        request.setReferenciaExterna("REF-001");

        when(clienteRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(BusinessException.class, () ->
                cobroService.registrarCobro(request)
        );
    }
}