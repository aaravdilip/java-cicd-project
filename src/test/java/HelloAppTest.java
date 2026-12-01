import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class HelloAppTest {

    @Test
    public void testAddition() {

        HelloApp app = new HelloApp();

        int actualResult = app.add(10, 20);

        assertEquals(30, actualResult);
    }
}
