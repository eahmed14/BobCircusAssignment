import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AcrobaticJUnitTest {

    private Acrobatic acrobatic;

    @BeforeEach
    public void setUp() {
        acrobatic = new Acrobatic("Elena", 28, 6, "Tightrope Walker", "images/acrobatic.png");
    }

    @Test
    public void testGetName() {
        assertEquals("Elena", acrobatic.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(28, acrobatic.getAge());
    }

    @Test
    public void testGetYearsWorked() {
        assertEquals(6, acrobatic.getYearsWorked());
    }

    @Test
    public void testGetJob() {
        assertEquals("Tightrope Walker", acrobatic.getJob());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/acrobatic.png", acrobatic.getImagePath());
    }

    @Test
    public void testToString() {
        String expected = "Acrobatic - Name: Elena, Age: 28, Job: Tightrope Walker, Years Worked: 6";
        assertEquals(expected, acrobatic.toString());
    }
}