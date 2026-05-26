package com.ecommerce.pedido.repository;

import com.ecommerce.pedido.entity.PedidoItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PedidoItemRepository extends JpaRepository<PedidoItem, Integer> {

    List<PedidoItem> findAllByPedidoId(Integer pedidoId);
}
