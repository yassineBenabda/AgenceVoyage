package com.av.model;

import java.math.BigDecimal;
import java.util.List;

public class Circuit {

    private final int id;
    private final String nom;
    private final String destination;
    private final int dureeJours;
    private final BigDecimal prixBase;
    private final List<Etape> etapes;

    public Circuit(int id, String nom, String destination,
                   int dureeJours, BigDecimal prixBase,
                   List<Etape> etapes) {

        if (id <= 0) {
            throw new IllegalArgumentException("Invalid circuit ID");
        }

        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException(
                    "Circuit name is required"
            );
        }

        if (destination == null || destination.isBlank()) {
            throw new IllegalArgumentException(
                    "Destination is required"
            );
        }

        if (dureeJours <= 0) {
            throw new IllegalArgumentException(
                    "Duration must be positive"
            );
        }

        if (prixBase == null || prixBase.signum() < 0) {
            throw new IllegalArgumentException("Invalid base price");
        }

        if (etapes == null) {
            throw new IllegalArgumentException(
                    "Stages list cannot be null"
            );
        }

        this.id = id;
        this.nom = nom;
        this.destination = destination;
        this.dureeJours = dureeJours;
        this.prixBase = prixBase;
        this.etapes = List.copyOf(etapes);
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getDestination() {
        return destination;
    }

    public int getDureeJours() {
        return dureeJours;
    }

    public BigDecimal getPrixBase() {
        return prixBase;
    }

    public List<Etape> getEtapes() {
        return etapes;
    }
}
