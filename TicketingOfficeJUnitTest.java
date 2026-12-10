import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TicketingOfficeJUnitTest {

    private TicketingOffice ticketingOffice;

    @BeforeEach
    public void setUp() {
        ticketingOffice = new TicketingOffice("Blue", 60.0, 40.0, "images/ticket_office.png");
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/ticket_office.png", ticketingOffice.getImagePath());
    }

    @Test
    public void testSetSize() {
        ticketingOffice.setSize(80.0, 50.0);
        assertEquals(80.0, ticketingOffice.getLength());
        assertEquals(50.0, ticketingOffice.getWidth());
        String expected = "\nBuilding Type: Ticketing Office \nColor: Blue \nSize: 80.0 x 50.0\n";
        assertEquals(expected, ticketingOffice.toString());
    }

    @Test
    public void testColorAndBuildingType() {
        assertEquals("Blue", ticketingOffice.getColor());
        ticketingOffice.setColor("Green");
        assertEquals("Green", ticketingOffice.getColor());

        assertEquals("Ticketing Office", ticketingOffice.getBuildingType());
        ticketingOffice.setBuildingType("VIP Box Office");
        assertEquals("VIP Box Office", ticketingOffice.getBuildingType());
    }

    @Test
    public void testToString() {
        String expected = "\nBuilding Type: Ticketing Office \nColor: Blue \nSize: 60.0 x 40.0\n";
        assertEquals(expected, ticketingOffice.toString());
    }
}