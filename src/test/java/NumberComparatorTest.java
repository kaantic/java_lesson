import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NumberComparatorTest {
    @Test
    void compareWhenGreater() {
        assertEquals("10 > 5", NumberComparator.compare(10, 5));
    }

    @Test
    void compareWhenLess() {
        assertEquals("3 < 8", NumberComparator.compare(3, 8));
    }

    @Test
    void compareWhenEqual() {
        assertEquals("7 == 7", NumberComparator.compare(7, 7));
    }
}