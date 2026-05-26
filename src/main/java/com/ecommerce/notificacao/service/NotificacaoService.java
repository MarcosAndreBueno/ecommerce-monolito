package com.ecommerce.notificacao.service;

import com.ecommerce.notificacao.entity.Notificacao;
import com.ecommerce.notificacao.payload.PagamentoConfirmacaoPayload;
import com.ecommerce.notificacao.payload.PedidoConfirmacaoPayload;
import com.ecommerce.notificacao.repository.NotificacaoRepository;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

import static com.ecommerce.shared.enums.NotificacaoTipo.PAGAMENTO_CONFIRMACAO;
import static com.ecommerce.shared.enums.NotificacaoTipo.PEDIDO_CONFIRMACAO;

@Service
@Slf4j
@RequiredArgsConstructor
public class NotificacaoService {

    private final NotificacaoRepository notificacaoRepository;
    private final EmailService emailService;

    @Async
    public void confirmarPedido(PedidoConfirmacaoPayload payload) throws MessagingException {
        log.info("Processando confirmação de pedido: {}", payload.pedidoReferencias());
        notificacaoRepository.save(
                Notificacao.builder()
                        .notificacaoTipo(PEDIDO_CONFIRMACAO)
                        .notificacaoDataCriacao(LocalDateTime.now())
                        .pedidoConfirmacaoPayload(payload)
                        .build()
        );
        var clienteNomeCompleto = payload.cliente().nome() + " " + payload.cliente().sobrenome();
        emailService.enviarEmailConfirmacaoPedido(
                payload.cliente().email(),
                clienteNomeCompleto,
                payload.valorTotal(),
                payload.pedidoReferencias(),
                payload.produtos()
        );
    }

    @Async
    public void confirmarPagamento(PagamentoConfirmacaoPayload payload) throws MessagingException {
        log.info("Processando confirmação de pagamento: {}", payload.pedidoReferencias());
        notificacaoRepository.save(
                Notificacao.builder()
                        .notificacaoTipo(PAGAMENTO_CONFIRMACAO)
                        .notificacaoDataCriacao(LocalDateTime.now())
                        .pagamentoConfirmacaoPayload(payload)
                        .build()
        );
        var clienteNomeCompleto = payload.clienteNome() + " " + payload.clienteSobrenome();
        emailService.enviarEmailConfirmacaoPagamento(
                payload.clienteEmail(),
                clienteNomeCompleto,
                payload.valorTotal(),
                payload.pedidoReferencias()
        );
    }
}
