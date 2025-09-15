import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    @DisplayName("doit renvoyer une addition")
    void testAddition() {
        assertEquals(23, calculator.add(12, 11));
        System.out.println("test1");
    }
    @Test
    void testSoustraction() {
        assertEquals(30, calculator.subtract(32, 2));
    }

    @Test
    void testMultiplication() {
        assertEquals(30, calculator.multiply(5, 6));
    }

    @Test
    void testDivision() {
        assertEquals(30, calculator.divide(150, 5));
    }

    @Test
    void testDivisionParZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(150, 0));
    }
}
