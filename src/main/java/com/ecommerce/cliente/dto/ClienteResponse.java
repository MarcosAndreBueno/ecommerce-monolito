package com.ecommerce.cliente.dto;

import com.ecommerce.cliente.entity.Endereco;

public record ClienteResponse(
        String id,
        String nome,
        String sobrenome,
        String email,
        Endereco endereco
) {
}
