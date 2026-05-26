package com.ecommerce.notificacao.payload;

import com.ecommerce.shared.enums.MetodoPagamento;

import java.math.BigDecimal;

public record PagamentoConfirmacaoPayload(
        String pedidoReferencias,
        BigDecimal valorTotal,
        MetodoPagamento metodoPagamento,
        String clienteNome,
        String clienteSobrenome,
        String clienteEmail
) {
}
