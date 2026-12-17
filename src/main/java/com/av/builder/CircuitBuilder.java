package com.av.builder;

import com.av.model.Circuit;
import com.av.model.Etape;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CircuitBuilder {

    private Integer id;
    private String nom;
    private String destination;
    private Integer dureeJours;
    private BigDecimal prixBase;
    private final List<Etape> etapes = new ArrayList<>();

    public CircuitBuilder id(int id) {
        this.id = id;
        return this;
    }

    public CircuitBuilder nom(String nom) {
        this.nom = nom;
        return this;
    }

    public CircuitBuilder destination(String destination) {
        this.destination = destination;
        return this;
    }

    public CircuitBuilder dureeJours(int dureeJours) {
        this.dureeJours = dureeJours;
        return this;
    }

    public CircuitBuilder prixBase(BigDecimal prixBase) {
        this.prixBase = prixBase;
        return this;
    }

    public CircuitBuilder ajouterEtape(Etape etape) {
        if (etape == null) {
            throw new IllegalArgumentException(
                    "Stage cannot be null"
            );
        }

        this.etapes.add(etape);
        return this;
    }

    public Circuit build() {

        if (id == null || nom == null || destination == null
                || dureeJours == null || prixBase == null) {
            throw new IllegalStateException(
                    "All required circuit fields must be provided"
            );
        }

        return new Circuit(
                id,
                nom,
                destination,
                dureeJours,
                prixBase,
                etapes
        );
    }
}
