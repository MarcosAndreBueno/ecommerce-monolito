package com.ecommerce.pedido.service;

import com.ecommerce.pedido.dto.PedidoItemMapper;
import com.ecommerce.pedido.dto.PedidoItemRequest;
import com.ecommerce.pedido.dto.PedidoItemResponse;
import com.ecommerce.pedido.repository.PedidoItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PedidoItemService {

    private final PedidoItemRepository pedidoItemRepository;
    private final PedidoItemMapper pedidoItemMapper;

    public Integer addPedidoItem(PedidoItemRequest request) {
        var pedidoItem = pedidoItemMapper.toPedidoItem(request);
        return pedidoItemRepository.save(pedidoItem).getId();
    }

    public List<PedidoItemResponse> findAllByPedidoId(Integer id) {
        return pedidoItemRepository.findAllByPedidoId(id)
                .stream()
                .map(pedidoItemMapper::toPedidoItemResponse)
                .collect(Collectors.toList());
    }
}
