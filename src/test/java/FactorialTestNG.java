import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class FactorialTestNG {

    @Test
    public void testFactorialZero() {
        assertEquals(Factorial.factorial(0), 1);
    }

    @Test
    public void testFactorialOne() {
        assertEquals(Factorial.factorial(1), 1);
    }

    @Test
    public void testFactorialPositive() {
        assertEquals(Factorial.factorial(5), 120);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testFactorialNegative() {
        Factorial.factorial(-1);
    }
}