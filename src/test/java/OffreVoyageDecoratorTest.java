
import com.av.decorator.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class OffreVoyageDecoratorTest {

    @Test
    void shouldCreateBaseTravelPackage() {
        OffreVoyage offre = new ForfaitVoyage(
                "Djerba",
                new BigDecimal("800.00")
        );

        assertEquals("Forfait voyage à Djerba", offre.getDescription());
        assertEquals(new BigDecimal("800.00"), offre.getPrix());
    }

    @Test
    void shouldAddGuideToTravelPackage() {
        OffreVoyage offre = new ForfaitVoyage(
                "Djerba",
                new BigDecimal("800.00")
        );

        offre = new GuideDecorator(offre);

        assertTrue(offre.getDescription().contains("Guide touristique"));
        assertEquals(new BigDecimal("900.00"), offre.getPrix());
    }

    @Test
    void shouldAddMealsToTravelPackage() {
        OffreVoyage offre = new ForfaitVoyage(
                "Djerba",
                new BigDecimal("800.00")
        );

        offre = new RepasDecorator(offre);

        assertTrue(offre.getDescription().contains("Repas"));
        assertEquals(new BigDecimal("850.00"), offre.getPrix());
    }

    @Test
    void shouldCombineAllServices() {
        OffreVoyage offre = new ForfaitVoyage(
                "Djerba",
                new BigDecimal("800.00")
        );

        offre = new GuideDecorator(offre);
        offre = new RepasDecorator(offre);
        offre = new ExcursionDecorator(offre);

        assertEquals(new BigDecimal("1030.00"), offre.getPrix());

        assertTrue(offre.getDescription().contains("Guide touristique"));
        assertTrue(offre.getDescription().contains("Repas"));
        assertTrue(offre.getDescription().contains("Excursion"));
    }
}