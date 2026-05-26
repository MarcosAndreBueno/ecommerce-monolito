package com.ecommerce.pedido.controller;

import com.ecommerce.pedido.dto.PedidoItemResponse;
import com.ecommerce.pedido.service.PedidoItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/pedido-itens")
@RequiredArgsConstructor
public class PedidoItemController {

    private final PedidoItemService pedidoItemService;

    @GetMapping("/pedidos/{pedido-id}")
    public ResponseEntity<List<PedidoItemResponse>> findByPedidoId(
            @PathVariable("pedido-id") Integer id
    ) {
        return ResponseEntity.ok(pedidoItemService.findAllByPedidoId(id));
    }
}
