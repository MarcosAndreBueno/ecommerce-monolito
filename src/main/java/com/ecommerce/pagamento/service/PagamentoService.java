package com.ecommerce.pagamento.service;

import com.ecommerce.notificacao.payload.PagamentoConfirmacaoPayload;
import com.ecommerce.notificacao.service.NotificacaoService;
import com.ecommerce.pagamento.dto.PagamentoMapper;
import com.ecommerce.pagamento.dto.PagamentoRequest;
import com.ecommerce.pagamento.repository.PagamentoRepository;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PagamentoService {

    private final PagamentoRepository pagamentoRepository;
    private final PagamentoMapper pagamentoMapper;
    private final NotificacaoService notificacaoService;

    public Integer addPagamento(PagamentoRequest request) {
        var pagamento = this.pagamentoRepository.save(this.pagamentoMapper.toPagamento(request));

        try {
            notificacaoService.confirmarPagamento(
                    new PagamentoConfirmacaoPayload(
                            request.pedidoReferencias(),
                            request.valorTotal(),
                            request.metodoPagamento(),
                            request.cliente().nome(),
                            request.cliente().sobrenome(),
                            request.cliente().email()
                    )
            );
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }

        return pagamento.getId();
    }
}
