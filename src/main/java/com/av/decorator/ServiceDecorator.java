package com.av.decorator;

import java.math.BigDecimal;

public abstract class ServiceDecorator implements OffreVoyage {

    protected final OffreVoyage offre;

    public ServiceDecorator(OffreVoyage offre) {
        if (offre == null) {
            throw new IllegalArgumentException("L'offre ne peut pas être null");
        }

        this.offre = offre;
    }

    @Override
    public String getDescription() {
        return offre.getDescription();
    }

    @Override
    public BigDecimal getPrix() {
        return offre.getPrix();
    }
}