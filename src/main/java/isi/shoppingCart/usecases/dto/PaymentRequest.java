package isi.shoppingCart.usecases.dto;

import java.math.BigDecimal;

public class PaymentRequest {
    private final String cardNumber;
    private final BigDecimal amount;

    public PaymentRequest(String cardNumber, BigDecimal amount) {
        this.cardNumber = cardNumber;
        this.amount = amount;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}