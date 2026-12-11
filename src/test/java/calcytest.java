

import org.junit.Test;
import static org.junit.Assert.*;

public class calcytest {

    calcy c = new calcy();

    @Test
    public void testAdd() {
        assertEquals(10, c.add(5, 5));
    }

    @Test
    public void testSubtract() {
        assertEquals(5, c.subtract(10, 5));
    }

    @Test
    public void testMultiply() {
        assertEquals(25, c.multiply(5, 5));
    }

    @Test
    public void testDivide() {
        assertEquals(5, c.divide(10, 2));
    }
}
