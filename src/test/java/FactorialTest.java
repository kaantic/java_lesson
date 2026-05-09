import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FactorialTest {
    @Test
    void factorialOfZero() {
        assertEquals(1, Factorial.factorial(0));
    }

    @Test
    void factorialOfPositive() {
        assertEquals(120, Factorial.factorial(5));
        assertEquals(1, Factorial.factorial(1));
    }

    @Test
    void factorialOfNegativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorial(-5));
    }
}