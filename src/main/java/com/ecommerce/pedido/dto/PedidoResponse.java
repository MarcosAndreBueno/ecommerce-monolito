package com.ecommerce.pedido.dto;

import com.ecommerce.shared.enums.MetodoPagamento;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record PedidoResponse(
        Integer id,
        String referencias,
        BigDecimal valorTotal,
        MetodoPagamento metodoPagamento,
        String clienteId
) {
}
