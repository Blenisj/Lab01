import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest
{
    Product p1, p2;

    @BeforeEach
    void setUp()
    {
        p1 = new Product("P100", "Laptop", "Gaming Laptop", 1299.99);
        p2 = new Product("P100", "Mouse", "Wireless Mouse", 29.99);
    }

    @Test
    void testConstructor()
    {
        assertEquals("Laptop", p1.getName());
        assertEquals("Gaming Laptop", p1.getDescription());
        assertEquals("P100", p1.getID());
        assertEquals(1299.99, p1.getCost());
    }

    @Test
    void testSetName()
    {
        p1.setName("Desktop");
        assertEquals("Desktop", p1.getName());
    }

    @Test
    void testSetDescription()
    {
        p1.setDescription("Office PC");
        assertEquals("Office PC", p1.getDescription());
    }

    @Test
    void testSetCost()
    {
        p1.setCost(999.99);
        assertEquals(999.99, p1.getCost());
    }

    @Test
    void testToCSV()
    {
        assertEquals("Laptop,Gaming Laptop,P100,1299.99", p1.toCSV());
    }

    @Test
    void testEquals()
    {
        assertEquals(p1, p2); // same ID
    }
}
