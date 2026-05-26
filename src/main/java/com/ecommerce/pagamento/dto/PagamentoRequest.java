package com.ecommerce.pagamento.dto;

import com.ecommerce.shared.enums.MetodoPagamento;

import java.math.BigDecimal;

public record PagamentoRequest(
        Integer id,
        BigDecimal valorTotal,
        MetodoPagamento metodoPagamento,
        Integer pedidoId,
        String pedidoReferencias,
        PagamentoClienteDTO cliente
) {
}
