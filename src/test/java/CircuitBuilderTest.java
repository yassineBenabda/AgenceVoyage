

import com.av.builder.CircuitBuilder;
import com.av.model.Circuit;
import com.av.model.Etape;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CircuitBuilderTest {

    @Test
    void shouldBuildCircuitWithAllFields() {

        Circuit circuit = new CircuitBuilder()
                .id(1)
                .nom("Circuit Djerba")
                .destination("Djerba")
                .dureeJours(5)
                .prixBase(new BigDecimal("800"))
                .build();

        assertNotNull(circuit);
        assertEquals("Circuit Djerba", circuit.getNom());
    }

    @Test
    void shouldRejectBuildWhenRequiredFieldsAreMissing() {

        CircuitBuilder builder = new CircuitBuilder()
                .id(1)
                .nom("Circuit Djerba");

        assertThrows(IllegalStateException.class,
                builder::build);
    }

    @Test
    void shouldRejectNullEtape() {

        CircuitBuilder builder = new CircuitBuilder();

        assertThrows(IllegalArgumentException.class,
                () -> builder.ajouterEtape(null));
    }

    @Test
    void shouldAddMultipleStages() {

        Circuit circuit = new CircuitBuilder()
                .id(1)
                .nom("Circuit Tunisie")
                .destination("Tunisie")
                .dureeJours(7)
                .prixBase(new BigDecimal("1200"))
                .ajouterEtape(
                        new Etape("Visite", "Djerba", 2))
                .ajouterEtape(
                        new Etape("Découverte", "Tozeur", 3))
                .build();

        assertEquals(2, circuit.getEtapes().size());
    }
}
