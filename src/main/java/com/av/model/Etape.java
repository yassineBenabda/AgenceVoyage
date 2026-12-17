package com.av.model;

public class Etape {

    private final String nom;
    private final String destination;
    private final int dureeJours;

    public Etape(String nom, String destination, int dureeJours) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Stage name is required");
        }
        if (destination == null || destination.isBlank()) {
            throw new IllegalArgumentException("Destination is required");
        }
        if (dureeJours <= 0) {
            throw new IllegalArgumentException("Duration must be positive");
        }

        this.nom = nom;
        this.destination = destination;
        this.dureeJours = dureeJours;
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
}

