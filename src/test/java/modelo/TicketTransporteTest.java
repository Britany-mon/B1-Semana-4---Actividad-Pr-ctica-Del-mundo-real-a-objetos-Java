package src.test.java.modelo;

import org.junit.Test;
import src.main.java.modelo.TicketTransporte;
import java.time.LocalDate;
import java.time.LocalTime;
import static org.junit.Assert.*;

public class TicketTransporteTest {

    @Test
    public void testConstructorValidaciones() {
        try {
            new TicketTransporte("", "Madrid", "Barcelona",
                    LocalDate.of(2025, 11, 1), LocalTime.of(9, 30),
                    15, "Primera Clase", 89.99);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}

        try {
            new TicketTransporte("Tren", "", "Barcelona",
                    LocalDate.of(2025, 11, 1), LocalTime.of(9, 30),
                    15, "Primera Clase", 89.99);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}

        try {
            new TicketTransporte("Tren", "Madrid", "Barcelona",
                    LocalDate.of(2024, 11, 1), LocalTime.of(9, 30),
                    15, "Primera Clase", 89.99);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}
    }

    @Test
    public void testSettersValidaciones() {
        TicketTransporte ticket = new TicketTransporte();

        try { ticket.setTipoTransporte(null); fail(); } catch (IllegalArgumentException ignored) {}
        try { ticket.setOrigen(null); fail(); } catch (IllegalArgumentException ignored) {}
        try { ticket.setDestino(null); fail(); } catch (IllegalArgumentException ignored) {}
        try { ticket.setFechaViaje(null); fail(); } catch (IllegalArgumentException ignored) {}
        try { ticket.setHoraViaje(null); fail(); } catch (IllegalArgumentException ignored) {}
        try { ticket.setAsiento(-1); fail(); } catch (IllegalArgumentException ignored) {}
        try { ticket.setTipoAsiento(null); fail(); } catch (IllegalArgumentException ignored) {}
        try { ticket.setPrecio(-1); fail(); } catch (IllegalArgumentException ignored) {}
    }

    @Test
    public void testConstructorValido() {
        LocalDate fecha = LocalDate.of(2025, 11, 1);
        LocalTime hora = LocalTime.of(9, 30);
        TicketTransporte ticket = new TicketTransporte(
                "Tren", "Madrid", "Barcelona", fecha, hora,
                15, "Primera Clase", 89.99
        );

        assertEquals("Tren", ticket.getTipoTransporte());
        assertEquals("Madrid", ticket.getOrigen());
        assertEquals("Barcelona", ticket.getDestino());
        assertEquals(fecha, ticket.getFechaViaje());
        assertEquals(hora, ticket.getHoraViaje());
        assertEquals(15, ticket.getAsiento());
        assertEquals("Primera Clase", ticket.getTipoAsiento());
        assertEquals(89.99, ticket.getPrecio(), 0.001);
    }
}