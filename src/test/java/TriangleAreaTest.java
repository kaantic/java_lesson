import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TriangleAreaTest {
    @Test
    void areaWithValidBaseAndHeight() {
        assertEquals(10.0, TriangleArea.area(5, 4));
    }

    @Test
    void areaWithZeroBaseThrows() {
        assertThrows(IllegalArgumentException.class, () -> TriangleArea.area(0, 4));
    }

    @Test
    void areaWithNegativeHeightThrows() {
        assertThrows(IllegalArgumentException.class, () -> TriangleArea.area(5, -2));
    }
}