import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    Person p1, p2;

    @BeforeEach
    void setUp()
    {
        p1 = new Person("00000A", "Bob", "Tester1", "Mr.", 1991);
        p2 = new Person("00000A","Sally", "Tester2", "Mrs.", 1975);
    }

    @Test
    void testConstructor()
    {
        assertEquals("Bob", p1.getFirstName());
        assertEquals("Tester1", p1.getLastName());
        assertEquals("00000A", p1.getIDNum());
        assertEquals("Mr.", p1.getTitle());
        assertEquals(1991, p1.getYOB());
    }

    @Test
    void testSetFirstName()
    {
        p1.setFirstName("Robert");
        assertEquals("Robert", p1.getFirstName());
    }

    @Test
    void testSetLastName()
    {
        p1.setLastName("Testerson");
        assertEquals("Testerson", p1.getLastName());
    }

    @Test
    void testSetTitle()
    {
        p1.setTitle("Dr.");
        assertEquals("Dr.", p1.getTitle());
    }

    @Test
    void testSetYOB()
    {
        p1.setYOB(1985);
        assertEquals(1985, p1.getYOB());
    }

    @Test
    void testFullName()
    {
        assertEquals("Bob Tester1", p1.fullName());
    }

    @Test
    void testFormalName()
    {
        assertEquals("Mr. Bob Tester1", p1.formalName());
    }

    @Test
    void testGetAgeWithYear()
    {
        assertEquals(34, p1.getAge(2025));
    }

    @Test
    void testGetAgeCurrentYear()
    {
        int currentYear = java.util.Calendar.getInstance()
                .get(java.util.Calendar.YEAR);

        assertEquals(currentYear - 1991, p1.getAge());
    }

    @Test
    void testToCSV()
    {
        assertEquals("Bob,Tester1,00000A,Mr.,1991", p1.toCSV());
    }

    @Test
    void testEquals()
    {
        assertEquals(p1, p2);
    }
}
