package com.av.decorator;

import java.math.BigDecimal;

public class RepasDecorator extends ServiceDecorator {

    public RepasDecorator(OffreVoyage offre) {
        super(offre);
    }

    @Override
    public String getDescription() {
        return offre.getDescription() + " + Repas";
    }

    @Override
    public BigDecimal getPrix() {
        return offre.getPrix().add(new BigDecimal("50.00"));
    }
}