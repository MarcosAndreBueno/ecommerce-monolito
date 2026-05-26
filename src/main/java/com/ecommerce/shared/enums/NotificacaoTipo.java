package com.ecommerce.shared.enums;

public enum NotificacaoTipo {
    PEDIDO_CONFIRMACAO(1),
    PAGAMENTO_CONFIRMACAO(2);

    private final int value;

    NotificacaoTipo(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
