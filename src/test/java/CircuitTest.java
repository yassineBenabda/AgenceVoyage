import com.av.model.Circuit;
import com.av.model.Etape;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class CircuitTest {

    @Test
    void shouldCreateValidCircuit() {
        Circuit circuit = new Circuit(
                1, "Circuit Djerba", "Djerba",
                5, new BigDecimal("800")
        );

        assertEquals("Circuit Djerba", circuit.getNom());
        assertEquals(new BigDecimal("800"), circuit.getPrixBase());
    }

    @Test
    void shouldAddEtapeToCircuit() {
        Circuit circuit = new Circuit(
                1, "Circuit Djerba", "Djerba",
                5, new BigDecimal("800")
        );

        Etape etape = new Etape("Visite Houmt Souk", "Djerba", 1);

        circuit.ajouterEtape(etape);

        assertEquals(1, circuit.getEtapes().size());
        assertEquals("Visite Houmt Souk",
                circuit.getEtapes().get(0).getNom());
    }

    @Test
    void shouldRejectNegativePrice() {
        assertThrows(IllegalArgumentException.class,
                () -> new Circuit(1, "Circuit", "Djerba",
                        5, new BigDecimal("-100")));
    }
}
