package com.av.decorator;

import java.math.BigDecimal;

public class GuideDecorator extends ServiceDecorator {

    public GuideDecorator(OffreVoyage offre) {
        super(offre);
    }

    @Override
    public String getDescription() {
        return offre.getDescription() + " + Guide touristique";
    }

    @Override
    public BigDecimal getPrix() {
        return offre.getPrix().add(new BigDecimal("100.00"));
    }
}