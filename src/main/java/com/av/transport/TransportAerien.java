package com.av.transport;

import java.math.BigDecimal;

public class TransportAerien implements Transport {

    @Override
    public String getType() {
        return "Transport aerien";
    }

    @Override
    public BigDecimal calculerSupplement() {
        return new BigDecimal("150.00");
    }
}