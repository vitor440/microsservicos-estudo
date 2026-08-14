package com.exchange.service;

import com.exchange.model.Cambio;
import com.exchange.repository.CambioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CambioService {

    @Autowired
    private CambioRepository repository;

    public List<Cambio> listar() {
        return repository.findAll();
    }

    public Cambio getCambio(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Erro"));
    }

    public Cambio finByFromAndTo(String from, String to) {
        return repository.findByFromAndTo(from, to)
                .orElseThrow(() -> new RuntimeException("Erro"));
    }


}
