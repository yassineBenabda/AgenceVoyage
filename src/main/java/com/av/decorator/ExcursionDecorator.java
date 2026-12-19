package com.av.decorator;

import java.math.BigDecimal;

public class ExcursionDecorator extends ServiceDecorator {

    public ExcursionDecorator(OffreVoyage offre) {
        super(offre);
    }

    @Override
    public String getDescription() {
        return offre.getDescription() + " + Excursion";
    }

    @Override
    public BigDecimal getPrix() {
        return offre.getPrix().add(new BigDecimal("80.00"));
    }
}