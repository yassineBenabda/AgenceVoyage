
import com.av.factory.TransportAerienFactory;
import com.av.factory.TransportBusFactory;
import com.av.factory.TransportFactory;
import com.av.transport.Transport;
import com.av.transport.TransportAerien;
import com.av.transport.TransportBus;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class TransportFactoryTest {

    @Test
    void shouldCreateAirTransport() {
        TransportFactory factory = new TransportAerienFactory();

        Transport transport = factory.creerTransport();

        assertNotNull(transport);
        assertInstanceOf(TransportAerien.class, transport);
        assertEquals("Transport aerien", transport.getType());
    }

    @Test
    void shouldCreateBusTransport() {
        TransportFactory factory = new TransportBusFactory();

        Transport transport = factory.creerTransport();

        assertNotNull(transport);
        assertInstanceOf(TransportBus.class, transport);
        assertEquals("Transport par bus", transport.getType());
    }

    @Test
    void shouldReturnCorrectSupplement() {
        Transport air = new TransportAerien();
        Transport bus = new TransportBus();

        assertEquals(
                new BigDecimal("150.00"),
                air.calculerSupplement()
        );

        assertEquals(
                new BigDecimal("50.00"),
                bus.calculerSupplement()
        );
    }
}