package com.books.books.proxy.Cambio;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "cambio-client", url = "localhost:8000")
public interface CambioClient {

    @GetMapping("/cambios")
    ResponseEntity<List<CambioDTO>> listarrrr();

    @GetMapping("/cambios/{amount}/{from}/{to}")
    ResponseEntity<CambioDTO> converted(@PathVariable("amount") Double amount,
                                            @PathVariable("from") String from,
                                            @PathVariable("to") String to);
}
