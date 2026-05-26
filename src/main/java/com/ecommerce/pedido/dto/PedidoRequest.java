package com.ecommerce.pedido.dto;

import com.ecommerce.produto.dto.ProdutoCompraRequest;
import com.ecommerce.shared.enums.MetodoPagamento;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record PedidoRequest(
        Integer id,
        String referencias,
        @NotNull(message = "Um método de pagamento deve ser informado")
        MetodoPagamento metodoPagamento,
        @NotBlank(message = "Cliente deve ser informado")
        String clienteId,
        @NotEmpty(message = "Deve ser feita a compra de pelo menos um produto")
        List<ProdutoCompraRequest> produtos
) {
}
