package com.ecommerce.shared.exception;

import java.util.Map;

public record ErrorResponse(
        Map<String, String> errors
) {
}
