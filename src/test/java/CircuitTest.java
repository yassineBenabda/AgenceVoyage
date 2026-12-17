import com.av.builder.CircuitBuilder;
import com.av.model.Circuit;
import com.av.model.Etape;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CircuitTest {

    @Test
    void shouldCreateValidCircuit() {

        Circuit circuit = new CircuitBuilder()
                .id(1)
                .nom("Circuit Djerba")
                .destination("Djerba")
                .dureeJours(5)
                .prixBase(new BigDecimal("800"))
                .build();

        assertEquals("Circuit Djerba", circuit.getNom());
        assertEquals("Djerba", circuit.getDestination());
        assertEquals(new BigDecimal("800"), circuit.getPrixBase());
    }

    @Test
    void shouldAddEtapeToCircuit() {

        Etape etape = new Etape(
                "Visite Houmt Souk", "Djerba", 1
        );

        Circuit circuit = new CircuitBuilder()
                .id(1)
                .nom("Circuit Djerba")
                .destination("Djerba")
                .dureeJours(5)
                .prixBase(new BigDecimal("800"))
                .ajouterEtape(etape)
                .build();

        assertEquals(1, circuit.getEtapes().size());
        assertEquals(
                "Visite Houmt Souk",
                circuit.getEtapes().get(0).getNom()
        );
    }

    @Test
    void shouldRejectNegativePrice() {

        assertThrows(IllegalArgumentException.class,
                () -> new CircuitBuilder()
                        .id(1)
                        .nom("Circuit")
                        .destination("Djerba")
                        .dureeJours(5)
                        .prixBase(new BigDecimal("-100"))
                        .build());
    }
}
