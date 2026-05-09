import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class NumberComparatorTestNG {

    @Test
    public void testCompareGreater() {
        assertEquals(NumberComparator.compare(5, 3), "5 > 3");
    }

    @Test
    public void testCompareLess() {
        assertEquals(NumberComparator.compare(2, 7), "2 < 7");
    }

    @Test
    public void testCompareEqual() {
        assertEquals(NumberComparator.compare(4, 4), "4 == 4");
    }
}