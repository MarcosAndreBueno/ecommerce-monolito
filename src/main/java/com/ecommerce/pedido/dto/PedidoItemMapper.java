package com.ecommerce.pedido.dto;

import com.ecommerce.pedido.entity.Pedido;
import com.ecommerce.pedido.entity.PedidoItem;
import org.springframework.stereotype.Service;

@Service
public class PedidoItemMapper {

    public PedidoItem toPedidoItem(PedidoItemRequest request) {
        return PedidoItem.builder()
                .produtoId(request.produtoId())
                .pedido(Pedido.builder()
                        .id(request.pedidoId())
                        .build())
                .quantidade(request.quantidade())
                .preco(request.preco())
                .build();
    }

    public PedidoItemResponse toPedidoItemResponse(PedidoItem pedidoItem) {
        return new PedidoItemResponse(
                pedidoItem.getId(),
                pedidoItem.getQuantidade(),
                pedidoItem.getPreco()
        );
    }
}
