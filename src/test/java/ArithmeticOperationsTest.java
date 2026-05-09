import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ArithmeticOperationsTest {
    @Test
    void testAdd() {
        assertEquals(7, ArithmeticOperations.add(3, 4));
    }

    @Test
    void testSubtract() {
        assertEquals(2, ArithmeticOperations.subtract(5, 3));
    }

    @Test
    void testMultiply() {
        assertEquals(20, ArithmeticOperations.multiply(4, 5));
    }

    @Test
    void testDivide() {
        assertEquals(3, ArithmeticOperations.divide(15, 5));
    }

    @Test
    void testDivideByZeroThrows() {
        assertThrows(ArithmeticException.class, () -> ArithmeticOperations.divide(10, 0));
    }
}