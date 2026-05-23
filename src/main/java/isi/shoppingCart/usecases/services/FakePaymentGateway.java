package isi.shoppingCart.usecases.services;

import isi.shoppingCart.usecases.dto.PaymentRequest;
import isi.shoppingCart.usecases.dto.PaymentResult;
import isi.shoppingCart.usecases.ports.PaymentGateway;

import java.math.BigDecimal;
import java.util.UUID;

// infrastructure/services/FakePaymentGateway.java
public class FakePaymentGateway implements PaymentGateway {

    @Override
    public PaymentResult process(PaymentRequest request) {

        if (request.getCardNumber().endsWith("0000")) {
            return PaymentResult.rejected("Tarjeta rechazada");
        }

        if (request.getAmount().compareTo(BigDecimal.valueOf(1000)) > 0) {
            return PaymentResult.rejected("Fondos insuficientes");
        }

        return PaymentResult.approved("Pago aprobado - MOCK-" + UUID.randomUUID());
    }
}