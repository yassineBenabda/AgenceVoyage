import com.av.model.Client;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ClientTest {

    @Test
    void shouldCreateValidClient() {
        Client client = new Client(
                1, "Ahmed Ben Ali",
                "ahmed@gmail.com", "22111222"
        );

        assertEquals("Ahmed Ben Ali", client.getNom());
        assertEquals("ahmed@gmail.com", client.getEmail());
    }

    @Test
    void shouldRejectInvalidId() {
        assertThrows(IllegalArgumentException.class,
                () -> new Client(0, "Ahmed",
                        "ahmed@gmail.com", "22111222"));
    }

    @Test
    void shouldRejectInvalidEmail() {
        assertThrows(IllegalArgumentException.class,
                () -> new Client(1, "Ahmed",
                        "invalid-email", "22111222"));
    }
}
