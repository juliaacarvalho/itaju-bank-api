package health;

import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.assertj.core.api.Assertions.assertThat;

class HealthControllerTest {

    @Test
    void deveRetornarStatusUp() {
        HealthController controller = new HealthController();
        Map<String, String> resposta = controller.health();
        assertThat(resposta).containsEntry("status", "UP");
    }
}
