package com.ecommerce.pedido.dto;

import java.math.BigDecimal;

public record PedidoItemResponse(
        Integer id,
        Integer quantidade,
        BigDecimal preco
) {
}
