package com.ecommerce.produto.repository;

import com.ecommerce.produto.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Integer> {

    List<Produto> findAllByIdInOrderById(List<Integer> ids);
}
