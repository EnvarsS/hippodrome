import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {
    @Test
    @Timeout(22)
    public void shouldFinishExecutionWithin22Seconds_whenMainIsCalled() throws Exception {
        Main.main(new String[]{});
    }
}