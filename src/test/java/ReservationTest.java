import com.av.builder.CircuitBuilder;
import com.av.model.Circuit;
import com.av.model.Client;
import com.av.model.Reservation;
import com.av.model.Saison;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ReservationTest {

    @Test
    void shouldCreateValidReservation() {

        Client client = new Client(
                1, "Ahmed Ben Ali",
                "ahmed@gmail.com", "22111222"
        );

        Circuit circuit = new CircuitBuilder()
                .id(1)
                .nom("Circuit Djerba")
                .destination("Djerba")
                .dureeJours(5)
                .prixBase(new BigDecimal("800"))
                .build();

        Reservation reservation = new Reservation(
                client,
                circuit,
                LocalDate.of(2026, 11, 25),
                2,
                Saison.HAUTE_SAISON
        );

        assertEquals(client, reservation.getClient());
        assertEquals(circuit, reservation.getCircuit());
        assertEquals(2, reservation.getNombrePersonnes());
        assertEquals(
                Saison.HAUTE_SAISON,
                reservation.getSaison()
        );
    }

    @Test
    void shouldRejectZeroPersons() {

        Client client = new Client(
                1, "Ahmed", "ahmed@gmail.com", "22111222"
        );

        Circuit circuit = new CircuitBuilder()
                .id(1)
                .nom("Circuit Djerba")
                .destination("Djerba")
                .dureeJours(5)
                .prixBase(new BigDecimal("800"))
                .build();

        assertThrows(IllegalArgumentException.class,
                () -> new Reservation(
                        client,
                        circuit,
                        LocalDate.now(),
                        0,
                        Saison.BASSE_SAISON
                ));
    }
}
