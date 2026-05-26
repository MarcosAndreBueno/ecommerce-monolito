package com.ecommerce.produto.controller;

import com.ecommerce.produto.dto.ProdutoCompraRequest;
import com.ecommerce.produto.dto.ProdutoCompraResponse;
import com.ecommerce.produto.dto.ProdutoRequest;
import com.ecommerce.produto.dto.ProdutoResponse;
import com.ecommerce.produto.service.ProdutoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/produtos")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<Integer> addProduto(@RequestBody @Valid ProdutoRequest request) {
        return ResponseEntity.ok(produtoService.addProduto(request));
    }

    @PostMapping("/comprar")
    public ResponseEntity<List<ProdutoCompraResponse>> comprarProdutos(
            @RequestBody List<ProdutoCompraRequest> request
    ) {
        return ResponseEntity.ok(produtoService.comprarProdutos(request));
    }

    @GetMapping("/{produto-id}")
    public ResponseEntity<ProdutoResponse> findById(@PathVariable("produto-id") Integer id) {
        return ResponseEntity.ok(produtoService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<ProdutoResponse>> findAll() {
        return ResponseEntity.ok(produtoService.findAll());
    }
}
