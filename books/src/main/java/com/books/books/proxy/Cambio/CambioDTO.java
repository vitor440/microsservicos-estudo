package com.books.books.proxy.Cambio;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CambioDTO {

    private Long id;

    private String fromCurrency;

    private String toCurrency;

    private Double conversionFactor;

    private String port;

    private Double convertedValue;
}
