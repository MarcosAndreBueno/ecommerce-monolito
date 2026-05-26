package com.ecommerce.pedido.service;

import com.ecommerce.cliente.service.ClienteService;
import com.ecommerce.notificacao.payload.PedidoConfirmacaoPayload;
import com.ecommerce.notificacao.service.NotificacaoService;
import com.ecommerce.pagamento.dto.PagamentoClienteDTO;
import com.ecommerce.pagamento.dto.PagamentoRequest;
import com.ecommerce.pagamento.service.PagamentoService;
import com.ecommerce.pedido.dto.*;
import com.ecommerce.pedido.exception.PedidoException;
import com.ecommerce.pedido.repository.PedidoRepository;
import com.ecommerce.produto.dto.ProdutoCompraResponse;
import com.ecommerce.produto.service.ProdutoService;
import jakarta.mail.MessagingException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final PedidoMapper pedidoMapper;
    private final PedidoItemService pedidoItemService;
    private final ClienteService clienteService;
    private final ProdutoService produtoService;
    private final PagamentoService pagamentoService;
    private final NotificacaoService notificacaoService;

    @Transactional
    public Integer addPedido(PedidoRequest request) throws MessagingException {

        var cliente = clienteService.findById(request.clienteId());

        var produtosComprados = produtoService.comprarProdutos(request.produtos());

        BigDecimal valorTotal = produtosComprados.stream()
                .map(ProdutoCompraResponse::preco)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        var pedido = this.pedidoRepository.save(pedidoMapper.toPedido(request, valorTotal));

        for (var requestCompra : request.produtos()) {
            pedidoItemService.addPedidoItem(
                    new PedidoItemRequest(
                            null,
                            pedido.getId(),
                            requestCompra.produtoId(),
                            requestCompra.quantidade(),
                            produtosComprados.stream()
                                    .filter(p -> p.produtoId().equals(requestCompra.produtoId()))
                                    .findFirst()
                                    .orElseThrow()
                                    .preco()
                    )
            );
        }

        pagamentoService.addPagamento(
                new PagamentoRequest(
                        null,
                        valorTotal,
                        request.metodoPagamento(),
                        pedido.getId(),
                        pedido.getReferencias(),
                        new PagamentoClienteDTO(
                                cliente.id(),
                                cliente.nome(),
                                cliente.sobrenome(),
                                cliente.email()
                        )
                )
        );

        notificacaoService.confirmarPedido(
                new PedidoConfirmacaoPayload(
                        request.referencias(),
                        valorTotal,
                        request.metodoPagamento(),
                        cliente,
                        produtosComprados
                )
        );

        return pedido.getId();
    }

    public List<PedidoResponse> findAllPedidos() {
        return this.pedidoRepository.findAll()
                .stream()
                .map(this.pedidoMapper::toPedidoResponse)
                .collect(Collectors.toList());
    }

    public PedidoResponse findById(Integer id) {
        return this.pedidoRepository.findById(id)
                .map(this.pedidoMapper::toPedidoResponse)
                .orElseThrow(() -> new EntityNotFoundException(
                        String.format("Nenhum pedido encontrado para o ID: %d", id)
                ));
    }
}
