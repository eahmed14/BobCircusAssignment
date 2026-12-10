import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ArenaJUnitTest {

    private Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Arena("Red", 100.0, 50.0, "images/arena.png");
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/arena.png", arena.getImagePath());
    }

    @Test
    public void testSetSize() {
        arena.setSize(120.0, 60.0);
        assertEquals(120.0, arena.getLength());
        assertEquals(60.0, arena.getWidth());
        String expected = "\nBuilding Type: Arena \nColor: Red \nSize: 120.0 x 60.0\n";
        assertEquals(expected, arena.toString());
    }

    @Test
    public void testColorAndBuildingType() {
        assertEquals("Red", arena.getColor());
        arena.setColor("Gold");
        assertEquals("Gold", arena.getColor());

        assertEquals("Arena", arena.getBuildingType());
        arena.setBuildingType("Main Arena");
        assertEquals("Main Arena", arena.getBuildingType());
    }

    @Test
    public void testToString() {
        String expected = "\nBuilding Type: Arena \nColor: Red \nSize: 100.0 x 50.0\n";
        assertEquals(expected, arena.toString());
    }
}