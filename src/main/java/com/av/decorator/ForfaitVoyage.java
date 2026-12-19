package com.av.decorator;

import java.math.BigDecimal;

public class ForfaitVoyage implements OffreVoyage {

    private final String destination;
    private final BigDecimal prix;

    public ForfaitVoyage(String destination, BigDecimal prix) {
        if (destination == null || destination.isBlank()) {
            throw new IllegalArgumentException("Destination obligatoire");
        }

        if (prix == null || prix.signum() < 0) {
            throw new IllegalArgumentException("Prix invalide");
        }

        this.destination = destination;
        this.prix = prix;
    }

    @Override
    public String getDescription() {
        return "Forfait voyage à " + destination;
    }

    @Override
    public BigDecimal getPrix() {
        return prix;
    }
}