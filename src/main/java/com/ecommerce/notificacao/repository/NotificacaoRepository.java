package com.ecommerce.notificacao.repository;

import com.ecommerce.notificacao.entity.Notificacao;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface NotificacaoRepository extends MongoRepository<Notificacao, String> {
}
