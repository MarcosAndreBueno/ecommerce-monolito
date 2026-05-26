package com.ecommerce.pedido.dto;

import java.math.BigDecimal;

public record PedidoItemRequest(
        Integer id,
        Integer pedidoId,
        Integer produtoId,
        Integer quantidade,
        BigDecimal preco
) {
}
