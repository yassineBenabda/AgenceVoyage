package com.av.facade;

import com.av.model.Reservation;
import com.av.transport.Transport;
import com.av.decorator.OffreVoyage;

import java.math.BigDecimal;

public class ReservationResult {

    private final Reservation reservation;
    private final Transport transport;
    private final OffreVoyage offre;

    public ReservationResult(
            Reservation reservation,
            Transport transport,
            OffreVoyage offre) {

        this.reservation = reservation;
        this.transport = transport;
        this.offre = offre;
    }

    public Reservation getReservation() {
        return reservation;
    }

    public Transport getTransport() {
        return transport;
    }

    public OffreVoyage getOffre() {
        return offre;
    }

    public BigDecimal getPrixTotal() {
        return offre.getPrix().add(transport.calculerSupplement())
                .multiply(
                        BigDecimal.valueOf(
                                reservation.getNombrePersonnes()
                        )
                );
    }
}