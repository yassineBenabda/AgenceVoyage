import com.av.model.Etape;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EtapeTest {

    @Test
    void shouldCreateValidEtape() {
        Etape etape = new Etape("Visite", "Djerba", 2);

        assertEquals("Visite", etape.getNom());
        assertEquals("Djerba", etape.getDestination());
        assertEquals(2, etape.getDureeJours());
    }

    @Test
    void shouldRejectInvalidDuration() {
        assertThrows(IllegalArgumentException.class,
                () -> new Etape("Visite", "Djerba", 0));
    }
}
