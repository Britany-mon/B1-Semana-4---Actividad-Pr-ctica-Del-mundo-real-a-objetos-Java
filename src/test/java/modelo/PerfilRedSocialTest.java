package src.test.java.modelo;

import org.junit.Test;
import src.main.java.modelo.PerfilRedSocial;
import java.time.LocalDateTime;
import java.util.Arrays;
import static org.junit.Assert.*;

public class PerfilRedSocialTest {

    @Test
    public void testConstructorValidaciones() {
        try {
            new PerfilRedSocial("", "usuario@email.com",
                    LocalDateTime.of(2024, 1, 1, 12, 0),
                    true, 1500,
                    Arrays.asList("Tecnología", "Viajes"),
                    "Bio", "https://ejemplo.com/foto.jpg");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}

        try {
            new PerfilRedSocial("usuario123", "emailinvalido",
                    LocalDateTime.of(2024, 1, 1, 12, 0),
                    true, 1500,
                    Arrays.asList("Tecnología", "Viajes"),
                    "Bio", "https://ejemplo.com/foto.jpg");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}

        try {
            new PerfilRedSocial("usuario123", "usuario@email.com",
                    LocalDateTime.of(2026, 1, 1, 12, 0),
                    true, 1500,
                    Arrays.asList("Tecnología", "Viajes"),
                    "Bio", "https://ejemplo.com/foto.jpg");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException ignored) {}
    }

    @Test
    public void testSettersValidaciones() {
        PerfilRedSocial perfil = new PerfilRedSocial();

        try { perfil.setNombreUsuario(null); fail(); } catch (IllegalArgumentException ignored) {}
        try { perfil.setCorreo("emailinvalido"); fail(); } catch (IllegalArgumentException ignored) {}
        try { perfil.setFechaCreacion(null); fail(); } catch (IllegalArgumentException ignored) {}
        try { perfil.setNumSeguidores(-1); fail(); } catch (IllegalArgumentException ignored) {}
        try { perfil.setBiografia(new String(new char[501]).replace('\0', 'a')); fail(); } catch (IllegalArgumentException ignored) {}
        try { perfil.setUrlFotoPerfil("urlInvalida"); fail(); } catch (IllegalArgumentException ignored) {}
    }

    @Test
    public void testConstructorValido() {
        LocalDateTime fecha = LocalDateTime.of(2024, 1, 1, 12, 0);
        PerfilRedSocial perfil = new PerfilRedSocial(
                "usuario123", "usuario@email.com", fecha,
                true, 1500,
                Arrays.asList("Tecnología", "Viajes"),
                "Bio", "https://ejemplo.com/foto.jpg"
        );

        assertEquals("usuario123", perfil.getNombreUsuario());
        assertEquals("usuario@email.com", perfil.getCorreo());
        assertEquals(fecha, perfil.getFechaCreacion());
        assertTrue(perfil.isEsCuentaVerificada());
        assertEquals(1500, perfil.getNumSeguidores());
        assertEquals(2, perfil.getIntereses().size());
        assertEquals("Bio", perfil.getBiografia());
        assertEquals("https://ejemplo.com/foto.jpg", perfil.getUrlFotoPerfil());
    }
}