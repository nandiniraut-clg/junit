

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class addTest {

    add add_var = new add();

    @Test
    public void testAdd() {
        assertEquals(5, add_var.addnumbers(2, 3));
        assertEquals(-7, add_var.addnumbers(-4, -3));
        assertEquals(201, add_var.addnumbers(201, 0));

    }
}