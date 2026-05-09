import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class ArithmeticOperationsTestNG {

    @Test
    public void testAdd() {
        assertEquals(ArithmeticOperations.add(2, 3), 5);
    }

    @Test
    public void testSubtract() {
        assertEquals(ArithmeticOperations.subtract(5, 3), 2);
    }

    @Test
    public void testMultiply() {
        assertEquals(ArithmeticOperations.multiply(3, 5), 15);
    }

    @Test
    public void testDivide() {
        assertEquals(ArithmeticOperations.divide(10, 2), 5);
    }

    @Test(expectedExceptions = ArithmeticException.class)
    public void testDivideByZero() {
        ArithmeticOperations.divide(10, 0);
    }
}