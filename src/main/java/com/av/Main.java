package com.av;

import com.av.builder.CircuitBuilder;
import com.av.decorator.*;
import com.av.facade.*;
import com.av.factory.*;
import com.av.model.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final List<Circuit> circuits = creerCircuits();

    public static void main(String[] args) {

        int choix;

        do {
            afficherMenu();
            choix = lireEntier("Votre choix : ");

            switch (choix) {
                case 1:
                    afficherCircuits();
                    break;

                case 2:
                    effectuerReservation();
                    break;

                case 3:
                    afficherTarifs();
                    break;

                case 0:
                    System.out.println("Merci d'avoir choisi notre agence !");
                    break;

                default:
                    System.out.println("Choix invalide. Réessayez.");
            }

        } while (choix != 0);

        scanner.close();
    }

    // Création des circuits avec Builder
    private static List<Circuit> creerCircuits() {

        Circuit djerba = new CircuitBuilder()
                .id(1)
                .nom("Séjour à Djerba")
                .destination("Djerba")
                .dureeJours(5)
                .prixBase(new BigDecimal("800.00"))
                .build();

        Circuit sousse = new CircuitBuilder()
                .id(2)
                .nom("Découverte de Sousse")
                .destination("Sousse")
                .dureeJours(3)
                .prixBase(new BigDecimal("500.00"))
                .build();

        return List.of(djerba, sousse);
    }

    private static void afficherMenu() {

        System.out.println("\n====================================");
        System.out.println("       AGENCE DE VOYAGES");
        System.out.println("====================================");
        System.out.println("1. Consulter les circuits");
        System.out.println("2. Réserver un voyage");
        System.out.println("3. Afficher les tarifs");
        System.out.println("0. Quitter");
        System.out.println("====================================");
    }

    private static void afficherCircuits() {

        System.out.println("\n--------- CIRCUITS DISPONIBLES ---------");

        for (Circuit circuit : circuits) {
            System.out.println("ID          : " + circuit.getId());
            System.out.println("Nom         : " + circuit.getNom());
            System.out.println("Destination : " + circuit.getDestination());
            System.out.println("Durée       : " + circuit.getDureeJours() + " jours");
            System.out.println("Prix        : " + circuit.getPrixBase() + " DT");
            System.out.println("----------------------------------------");
        }
    }

    private static void afficherTarifs() {

        System.out.println("\n--------- TARIFS DES SERVICES ---------");
        System.out.println("Transport aérien : 150 DT / personne");
        System.out.println("Transport par bus : 50 DT / personne");
        System.out.println("Guide touristique : 100 DT / personne");
        System.out.println("Repas : 50 DT / personne");
        System.out.println("Excursion : 80 DT / personne");
        System.out.println("---------------------------------------");

        afficherCircuits();
    }

    private static void effectuerReservation() {

        System.out.println("\n========= NOUVELLE RESERVATION =========");

        // Informations du client
        System.out.print("Nom complet : ");
        String nom = scanner.nextLine();

        System.out.print("Email : ");
        String email = scanner.nextLine();

        System.out.print("Téléphone : ");
        String telephone = scanner.nextLine();

        Client client;

        try {
            client = new Client(1, nom, email, telephone);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur client : " + e.getMessage());
            return;
        }

        // Choix du circuit
        afficherCircuits();

        int circuitId = lireEntier("Choisir l'ID du circuit : ");

        Circuit circuit = circuits.stream()
                .filter(c -> c.getId() == circuitId)
                .findFirst()
                .orElse(null);

        if (circuit == null) {
            System.out.println("Circuit introuvable.");
            return;
        }

        // Date et nombre de personnes
        LocalDate date;
        try {
            System.out.print("Date de réservation (AAAA-MM-JJ) : ");
            date = LocalDate.parse(scanner.nextLine());
        } catch (Exception e) {
            System.out.println("Format de date invalide.");
            return;
        }

        int nombrePersonnes = lireEntier("Nombre de personnes : ");

        if (nombrePersonnes <= 0) {
            System.out.println("Le nombre de personnes doit être positif.");
            return;
        }

        // Saison
        System.out.println("\n1. Basse saison");
        System.out.println("2. Haute saison");

        int choixSaison = lireEntier("Choisir la saison : ");

        Saison saison;

        if (choixSaison == 1) {
            saison = Saison.BASSE_SAISON;
        } else if (choixSaison == 2) {
            saison = Saison.HAUTE_SAISON;
        } else {
            System.out.println("Saison invalide.");
            return;
        }

        // Transport
        System.out.println("\n1. Transport aérien");
        System.out.println("2. Transport par bus");

        int choixTransport = lireEntier("Choisir le transport : ");

        TransportFactory transportFactory;

        if (choixTransport == 1) {
            transportFactory = new TransportAerienFactory();
        } else if (choixTransport == 2) {
            transportFactory = new TransportBusFactory();
        } else {
            System.out.println("Transport invalide.");
            return;
        }

        // Services supplémentaires
        System.out.println("\n--------- SERVICES SUPPLEMENTAIRES ---------");

        boolean avecGuide = lireOuiNon("Ajouter un guide ? (oui/non) : ");
        boolean avecRepas = lireOuiNon("Ajouter les repas ? (oui/non) : ");
        boolean avecExcursion = lireOuiNon("Ajouter une excursion ? (oui/non) : ");

        // Facade : coordination de la réservation
        try {
            ReservationFacade facade = new ReservationFacade();

            ReservationResult resultat = facade.reserver(
                    client,
                    circuit,
                    date,
                    nombrePersonnes,
                    saison,
                    transportFactory,
                    avecGuide,
                    avecRepas,
                    avecExcursion
            );

            afficherConfirmation(resultat);

        } catch (IllegalArgumentException e) {
            System.out.println("Réservation impossible : " + e.getMessage());
        }
    }

    private static void afficherConfirmation(ReservationResult resultat) {

        System.out.println("\n========================================");
        System.out.println("       CONFIRMATION DE RESERVATION");
        System.out.println("========================================");

        System.out.println("Client : "
                + resultat.getReservation().getClient().getNom());

        System.out.println("Destination : "
                + resultat.getReservation().getCircuit().getDestination());

        System.out.println("Date : "
                + resultat.getReservation().getDateReservation());

        System.out.println("Nombre de personnes : "
                + resultat.getReservation().getNombrePersonnes());

        System.out.println("Saison : "
                + resultat.getReservation().getSaison());

        System.out.println("Transport : "
                + resultat.getTransport().getType());

        System.out.println("Offre : "
                + resultat.getOffre().getDescription());

        System.out.println("Prix total : "
                + resultat.getPrixTotal() + " DT");

        System.out.println("========================================");
        System.out.println("Réservation créée avec succès !");
    }

    private static int lireEntier(String message) {

        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Veuillez saisir un nombre valide.");
            }
        }
    }

    private static boolean lireOuiNon(String message) {

        while (true) {
            System.out.print(message);

            String reponse = scanner.nextLine().trim();

            if (reponse.equalsIgnoreCase("oui")) {
                return true;
            }

            if (reponse.equalsIgnoreCase("non")) {
                return false;
            }

            System.out.println("Répondez par oui ou non.");
        }
    }
}