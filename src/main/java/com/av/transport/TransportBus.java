package com.av.transport;

import java.math.BigDecimal;

public class TransportBus implements Transport {

    @Override
    public String getType() {
        return "Transport par bus";
    }

    @Override
    public BigDecimal calculerSupplement() {
        return new BigDecimal("50.00");
    }
}