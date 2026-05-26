package com.ecommerce.produto.dto;

import java.math.BigDecimal;

public record ProdutoCompraResponse(
        Integer produtoId,
        String nome,
        String descricao,
        BigDecimal preco,
        Integer quantidade
) {
}
