package com.lagiron.cobroapi.repository;

import com.lagiron.cobroapi.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findByDpi(String dpi);

    boolean existsByDpi(String dpi);
}