package ut2EstrucControl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class Ejercicio24ExaIntervalosXXXTest {

    @Test
    void testSuma() {
        assertEquals(25,
                Ejercicio24ExaIntervalosXXX.suma(3, 7));
    }

    @Test
    void testSumaUnSoloNumero() {
        assertEquals(5,
        		Ejercicio24ExaIntervalosXXX.suma(5, 5));
    }

    @Test
    void testMedia() {
        assertEquals(5.0,
        		Ejercicio24ExaIntervalosXXX.media(3, 7));
    }

    @Test
    void testMediaDecimal() {
        assertEquals(2.5,
        		Ejercicio24ExaIntervalosXXX.media(1, 4));
    }
}