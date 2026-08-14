package com.exchange.controller;

import com.exchange.model.Cambio;
import com.exchange.service.CambioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/cambios")
public class CambioController {

    @Autowired
    private CambioService service;

    @GetMapping
    public ResponseEntity<List<Cambio>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cambio> getBook(@PathVariable("id") Long id) {
        Cambio cambio = service.getCambio(id);
        int port = ServletUriComponentsBuilder.fromCurrentRequestUri().build().getPort();
        cambio.setPort("PORT: " + port);
        return ResponseEntity.ok(cambio);
    }

    @GetMapping("/{amount}/{from}/{to}")
    public ResponseEntity<Cambio> converted(@PathVariable("amount") Double amount,
                                            @PathVariable("from") String from,
                                            @PathVariable("to") String to) {
        int port = ServletUriComponentsBuilder.fromCurrentRequestUri().build().getPort();
        Cambio cambio = service.finByFromAndTo(from, to);
        cambio.setPort("PORT: " + port);
        cambio.setConvertedValue(cambio.getConversionFactor() * amount);
        return ResponseEntity.ok(cambio);
    }


}
