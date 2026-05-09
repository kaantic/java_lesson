import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class TriangleAreaTestNG {

    @Test
    public void testAreaPositive() {
        assertEquals(TriangleArea.area(5.0, 4.0), 10.0);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testBaseZero() {
        TriangleArea.area(0, 4);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testHeightNegative() {
        TriangleArea.area(5, -2);
    }
}