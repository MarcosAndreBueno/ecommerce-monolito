package com.ecommerce.notificacao.payload;

import com.ecommerce.cliente.dto.ClienteResponse;
import com.ecommerce.produto.dto.ProdutoCompraResponse;
import com.ecommerce.shared.enums.MetodoPagamento;

import java.math.BigDecimal;
import java.util.List;

public record PedidoConfirmacaoPayload(
        String pedidoReferencias,
        BigDecimal valorTotal,
        MetodoPagamento metodoPagamento,
        ClienteResponse cliente,
        List<ProdutoCompraResponse> produtos
) {
}
