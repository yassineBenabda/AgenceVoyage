package com.av.transport;

import java.math.BigDecimal;

public interface Transport {
    String getType();

    BigDecimal calculerSupplement();
}