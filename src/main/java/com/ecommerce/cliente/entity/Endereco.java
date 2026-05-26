package com.ecommerce.cliente.entity;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Endereco {

    private String rua;
    private String numero;
    private String cep;
}
