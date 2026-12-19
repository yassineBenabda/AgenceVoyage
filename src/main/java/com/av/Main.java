package com.av;

import com.av.decorator.*;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        // 1. Créer le forfait de base
        OffreVoyage offre = new ForfaitVoyage(
                "Djerba",
                new BigDecimal("800.00")
        );

        // 2. Ajouter un guide
        offre = new GuideDecorator(offre);

        // 3. Ajouter les repas
        offre = new RepasDecorator(offre);

        // 4. Ajouter une excursion
        offre = new ExcursionDecorator(offre);

        // 5. Afficher le résultat
        System.out.println("Description : " + offre.getDescription());
        System.out.println("Prix final : " + offre.getPrix() + " DT");
    }
}