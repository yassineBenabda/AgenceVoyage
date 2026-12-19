package com.av.facade;

import com.av.decorator.*;
import com.av.factory.TransportFactory;
import com.av.model.*;
import com.av.transport.Transport;

import java.time.LocalDate;

public class ReservationFacade {

    public ReservationResult reserver(
            Client client,
            Circuit circuit,
            LocalDate date,
            int nombrePersonnes,
            Saison saison,
            TransportFactory transportFactory,
            boolean avecGuide,
            boolean avecRepas,
            boolean avecExcursion) {

        // 1. Vérifier les informations
        if (client == null || circuit == null ||
                date == null || saison == null ||
                transportFactory == null) {
            throw new IllegalArgumentException(
                    "Les informations de réservation sont obligatoires"
            );
        }

        // 2. Créer la réservation
        Reservation reservation = new Reservation(
                client,
                circuit,
                date,
                nombrePersonnes,
                saison
        );

        // 3. Créer le transport avec Factory Method
        Transport transport = transportFactory.creerTransport();

        // 4. Créer le forfait de base
        OffreVoyage offre = new ForfaitVoyage(
                circuit.getDestination(),
                circuit.getPrixBase()
        );

        // 5. Ajouter les services avec Decorator
        if (avecGuide) {
            offre = new GuideDecorator(offre);
        }

        if (avecRepas) {
            offre = new RepasDecorator(offre);
        }

        if (avecExcursion) {
            offre = new ExcursionDecorator(offre);
        }

        // 6. Retourner le résultat
        return new ReservationResult(
                reservation,
                transport,
                offre
        );
    }
}