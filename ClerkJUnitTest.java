import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ClerkJUnitTest {

    private Clerk clerk;

    @BeforeEach
    public void setUp() {
        clerk = new Clerk("Billy", 22, 4, "Assists manager", "images/clerk.png");
    }

    @Test
    public void testGetName() {
        assertEquals("Billy", clerk.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(22, clerk.getAge());
    }

    @Test
    public void testGetYearsWorked() {
        assertEquals(4, clerk.getYearsWorked());
    }

    @Test
    public void testGetJob() {
        assertEquals("Assists manager", clerk.getJob());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/clerk.png", clerk.getImagePath());
    }

    @Test
    public void testToString() {
        String expected = "Clerk - Name: Billy, Age: 22, Job: Assists manager, Years Worked: 4";
        assertEquals(expected, clerk.toString());
    }
}