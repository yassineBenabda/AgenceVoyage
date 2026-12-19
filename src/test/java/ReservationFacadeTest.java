
import com.av.builder.CircuitBuilder;
import com.av.facade.ReservationFacade;
import com.av.facade.ReservationResult;
import com.av.factory.TransportAerienFactory;
import com.av.model.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ReservationFacadeTest {

    @Test
    void shouldCreateReservationWithAllServices() {

        Client client = new Client(
                1, "Ahmed Ben Ali",
                "ahmed@gmail.com", "22111222"
        );

        Circuit circuit = new CircuitBuilder()
                .id(1)
                .nom("Voyage Djerba")
                .destination("Djerba")
                .dureeJours(5)
                .prixBase(new BigDecimal("800.00"))
                .build();

        ReservationFacade facade = new ReservationFacade();

        ReservationResult result = facade.reserver(
                client,
                circuit,
                LocalDate.now(),
                2,
                Saison.HAUTE_SAISON,
                new TransportAerienFactory(),
                true,
                true,
                true
        );

        assertNotNull(result);
        assertEquals("Transport aerien", result.getTransport().getType());

        assertEquals(
                new BigDecimal("2360.00"),
                result.getPrixTotal()
        );
    }

    @Test
    void shouldRejectNullClient() {

        Circuit circuit = new CircuitBuilder()
                .id(1)
                .nom("Voyage Djerba")
                .destination("Djerba")
                .dureeJours(5)
                .prixBase(new BigDecimal("800.00"))
                .build();

        ReservationFacade facade = new ReservationFacade();

        assertThrows(IllegalArgumentException.class, () ->
                facade.reserver(
                        null,
                        circuit,
                        LocalDate.now(),
                        2,
                        Saison.HAUTE_SAISON,
                        new TransportAerienFactory(),
                        false,
                        false,
                        false
                )
        );
    }
}