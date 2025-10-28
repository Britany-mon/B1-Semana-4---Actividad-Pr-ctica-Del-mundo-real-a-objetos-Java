package src.test.java.modelo;

import org.junit.Test;
import src.main.java.modelo.CafeEspecialidad;
import java.time.LocalDate;
import java.util.Arrays;
import static org.junit.Assert.*;

public class CafeEspecialidadTest {

    @Test
    public void testConstructorValidaciones() {
        try {
            new CafeEspecialidad("", 85.5, 250, 15.99, 8,
                    LocalDate.of(2025, 10, 15), true,
                    Arrays.asList("Chocolate", "Caramelo"));
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}

        try {
            new CafeEspecialidad("Colombia", -1, 250, 15.99, 8,
                    LocalDate.of(2025, 10, 15), true,
                    Arrays.asList("Chocolate", "Caramelo"));
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}

        try {
            new CafeEspecialidad("Colombia", 85.5, 50, 15.99, 8,
                    LocalDate.of(2025, 10, 15), true,
                    Arrays.asList("Chocolate", "Caramelo"));
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}
    }

    @Test
    public void testSettersValidaciones() {
        CafeEspecialidad cafe = new CafeEspecialidad();

        try { cafe.setOrigen(null); fail(); } catch (IllegalArgumentException ignored) {}
        try { cafe.setTemp(101); fail(); } catch (IllegalArgumentException ignored) {}
        try { cafe.setTamanio(50); fail(); } catch (IllegalArgumentException ignored) {}
        try { cafe.setPrecio(-1); fail(); } catch (IllegalArgumentException ignored) {}
        try { cafe.setIntensidad(11); fail(); } catch (IllegalArgumentException ignored) {}
        try { cafe.setFechaTostado(null); fail(); } catch (IllegalArgumentException ignored) {}
    }

    @Test
    public void testConstructorValido() {
        LocalDate fecha = LocalDate.of(2025, 10, 15);
        CafeEspecialidad cafe = new CafeEspecialidad(
                "Colombia", 85.5, 250, 15.99, 8, fecha, true,
                Arrays.asList("Chocolate", "Caramelo")
        );

        assertEquals("Colombia", cafe.getOrigen());
        assertEquals(85.5, cafe.getTemp(), 0.001);
        assertEquals(250, cafe.getTamanio());
        assertEquals(15.99, cafe.getPrecio(), 0.001);
        assertEquals(8, cafe.getIntensidad());
        assertEquals(fecha, cafe.getFechaTostado());
        assertTrue(cafe.isEsOrganico());
        assertEquals(2, cafe.getNotas().size());
    }
}