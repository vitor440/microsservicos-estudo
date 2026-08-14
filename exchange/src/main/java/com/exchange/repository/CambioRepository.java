package com.exchange.repository;

import com.exchange.model.Cambio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface CambioRepository extends JpaRepository<Cambio, Long>, JpaSpecificationExecutor<Cambio> {

    Optional<Cambio> findByFromAndTo(String from, String to);
}
