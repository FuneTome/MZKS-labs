import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MainTest {
    @Test
    public void testEncrypt(){
        Main.setShifr();
        Assertions.assertEquals("бвг", Main.encrypt("абв"));
    }

    @Test
    public void testDecrypt(){
        Main.setUnShifr();
        Assertions.assertEquals("абв", Main.decrypt("бвг"));
    }
}
