package com.av;

import com.av.builder.CircuitBuilder;
import com.av.decorator.*;
import com.av.facade.*;
import com.av.factory.*;
import com.av.model.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        // Client
        Client client = new Client(
                1,
                "Ahmed Ben Ali",
                "ahmed@gmail.com",
                "22111222"
        );

        // Circuit construit avec Builder
        Circuit circuit = new CircuitBuilder()
                .id(1)
                .nom("Voyage Djerba")
                .destination("Djerba")
                .dureeJours(5)
                .prixBase(new BigDecimal("800.00"))
                .build();

        // Création de la façade
        ReservationFacade facade = new ReservationFacade();

        // Réservation complète
        ReservationResult resultat = facade.reserver(
                client,
                circuit,
                LocalDate.now(),
                2,
                Saison.HAUTE_SAISON,
                new TransportAerienFactory(),
                true,
                true,
                true
        );

        // Affichage
        System.out.println("===== CONFIRMATION =====");
        System.out.println("Client : " +
                resultat.getReservation().getClient().getNom());

        System.out.println("Destination : " +
                circuit.getDestination());

        System.out.println("Transport : " +
                resultat.getTransport().getType());

        System.out.println("Services : " +
                resultat.getOffre().getDescription());

        System.out.println("Nombre de personnes : 2");

        System.out.println("Prix total : " +
                resultat.getPrixTotal() + " DT");
    }
}