package es.usal.prograiii;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class PersonaTest {
    @Test
    void testDesdeString() {
        String cadena = "Paco,154,65";
        Persona p = Persona.desdeString(cadena);

        assertNotNull(p);
        assertEquals(p.getAltura(), 154);
        assertEquals(p.getPeso(), 65);
        assertEquals(p.getNombre(), "Paco");
    }

    @Test
    void testDesdeString_exeption() {
        String cadena = "Paco,154";
        
        assertThrows(IllegalArgumentException.class,
            ()-> Persona.desdeString(cadena));
        
    }
}
