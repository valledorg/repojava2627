package ut2EstrucControl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class EjercicioExa24IntervalosMarioTest {

	@Test
    void testSuma() {
        assertEquals(25,
        		EjercicioExa24IntervalosMario.suma(3, 7));
    }

    @Test
    void testSumaUnSoloNumero() {
        assertEquals(5,
        		EjercicioExa24IntervalosMario.suma(5, 5));
    }

    @Test
    void testMedia() {
        assertEquals(5.0,
        		EjercicioExa24IntervalosMario.media(3, 7));
    }

    @Test
    void testMediaDecimal() {
        assertEquals(2.5,
        		EjercicioExa24IntervalosMario.media(1, 4));
    }
}
