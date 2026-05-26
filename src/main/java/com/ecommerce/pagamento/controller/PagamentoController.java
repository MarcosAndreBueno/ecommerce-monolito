package com.ecommerce.pagamento.controller;

import com.ecommerce.pagamento.dto.PagamentoRequest;
import com.ecommerce.pagamento.service.PagamentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/pagamentos")
@RequiredArgsConstructor
public class PagamentoController {

    private final PagamentoService service;

    @PostMapping
    public ResponseEntity<Integer> addPagamento(@RequestBody @Valid PagamentoRequest request) {
        return ResponseEntity.ok(this.service.addPagamento(request));
    }
}
