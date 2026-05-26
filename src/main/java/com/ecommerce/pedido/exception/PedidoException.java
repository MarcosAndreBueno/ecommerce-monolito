package com.ecommerce.pedido.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class PedidoException extends RuntimeException {

    private final String msg;
}
