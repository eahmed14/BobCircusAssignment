import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CircusDriverAppJUnitTest {

    private Circus circus;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUp() {
        circus = new Circus();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
        outputStream.reset();
    }

    @Test
    public void testConstructorInitializesLists() {
        assertNotNull(circus.getAnimals());
        assertNotNull(circus.getPersons());
        assertNotNull(circus.getBuildings());
        assertTrue(circus.getAnimals().isEmpty());
        assertTrue(circus.getPersons().isEmpty());
        assertTrue(circus.getBuildings().isEmpty());
    }

    @Test
    public void testAddAnimalAndDisplay() {
        Animal dog = new Dog("Buddy", 3, "Canine", "Black", "images/Dog.jpg");
        circus.addAnimal(dog);
        assertEquals(1, circus.getAnimals().size());
        circus.displayAllAnimals();
        assertTrue(outputStream.toString().contains("Buddy"));
    }

    @Test
    public void testAddPersonAndDisplay() {
        Person clerk = new Clerk("Billy", 22, 4, "Ticket Clerk", "images/TicketingCashier.jpg");
        circus.addPerson(clerk);
        assertEquals(1, circus.getPersons().size());
        circus.displayAllPersons();
        assertTrue(outputStream.toString().contains("Billy"));
    }

    @Test
    public void testAddBuildingAndDisplay() {
        Building arena = new Arena("Red", 100.0, 50.0, "images/Arena.jpg");
        circus.addBuilding(arena);
        assertEquals(1, circus.getBuildings().size());
        circus.displayAllBuildings();
        assertTrue(outputStream.toString().contains("Arena"));
    }

    @Test
    public void testSortAnimalsByAge() {
        circus.addAnimal(new Lion("Simba", 5, "Panthera leo", "Golden", ""));
        circus.addAnimal(new Bird("Tweety", 2, "Canary", "Yellow", ""));
        circus.addAnimal(new Horse("Spirit", 4, "Mustang", "Brown", ""));

        circus.sortAnimalsByAge();
        List<Animal> animals = circus.getAnimals();
        assertEquals("Tweety", animals.get(0).getName());
        assertEquals("Spirit", animals.get(1).getName());
        assertEquals("Simba", animals.get(2).getName());
    }

    @Test
    public void testSortAnimalsByName() {
        circus.addAnimal(new Lion("Simba", 5, "Panthera leo", "Golden", ""));
        circus.addAnimal(new Bird("Tweety", 2, "Canary", "Yellow", ""));
        circus.addAnimal(new Dog("Buddy", 3, "Canine", "Black", ""));

        circus.sortAnimalsByName();
        List<Animal> animals = circus.getAnimals();
        assertEquals("Buddy", animals.get(0).getName());
        assertEquals("Simba", animals.get(1).getName());
        assertEquals("Tweety", animals.get(2).getName());
    }

    @Test
    public void testSearchAnimalByNameFound() {
        circus.addAnimal(new Bird("Tweety", 2, "Canary", "Yellow", ""));
        circus.searchAnimalByName("tweety");
        assertTrue(outputStream.toString().contains("Tweety"));
    }

    @Test
    public void testSearchAnimalByNameNotFound() {
        circus.addAnimal(new Bird("Tweety", 2, "Canary", "Yellow", ""));
        circus.searchAnimalByName("Nemo");
        assertTrue(outputStream.toString().contains("not found"));
    }

    @Test
    public void testDayOfWeekDiscounts() {
        assertEquals(0.10, DayOfWeek.MONDAY.getDiscount(), 0.0001);
        assertEquals(0.10, DayOfWeek.FRIDAY.getDiscount(), 0.0001);
        assertEquals(0.0, DayOfWeek.SATURDAY.getDiscount(), 0.0001);
        assertEquals(0.0, DayOfWeek.SUNDAY.getDiscount(), 0.0001);
    }
}
