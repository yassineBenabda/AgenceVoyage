package com.av.model;

import java.time.LocalDate;

public class Reservation {

    private final Client client;
    private final Circuit circuit;
    private final LocalDate dateReservation;
    private final int nombrePersonnes;
    private final Saison saison;

    public Reservation(Client client, Circuit circuit,
                       LocalDate dateReservation,
                       int nombrePersonnes, Saison saison) {

        if (client == null) {
            throw new IllegalArgumentException("Client is required");
        }
        if (circuit == null) {
            throw new IllegalArgumentException("Circuit is required");
        }
        if (dateReservation == null) {
            throw new IllegalArgumentException("Reservation date is required");
        }
        if (nombrePersonnes <= 0) {
            throw new IllegalArgumentException(
                    "Number of persons must be positive");
        }
        if (saison == null) {
            throw new IllegalArgumentException("Season is required");
        }

        this.client = client;
        this.circuit = circuit;
        this.dateReservation = dateReservation;
        this.nombrePersonnes = nombrePersonnes;
        this.saison = saison;
    }

    public Client getClient() {
        return client;
    }

    public Circuit getCircuit() {
        return circuit;
    }

    public LocalDate getDateReservation() {
        return dateReservation;
    }

    public int getNombrePersonnes() {
        return nombrePersonnes;
    }

    public Saison getSaison() {
        return saison;
    }
}

