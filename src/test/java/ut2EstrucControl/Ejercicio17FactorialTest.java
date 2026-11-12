package ut2EstrucControl;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class Ejercicio17FactorialTest {

	 @Test
	    void factorialDeCeroDebeSerUno() {
	        assertEquals(1, Ejercicio17Factorial.factorial(0));
	    }

	    @Test
	    void factorialDeUnoDebeSerUno() {
	        assertEquals(1, Ejercicio17Factorial.factorial(1));
	    }

	    @Test
	    void factorialDeTresDebeSerSeis() {
	        assertEquals(6, Ejercicio17Factorial.factorial(3));
	    }

	    @Test
	    void factorialDeCincoDebeSerCientoVeinte() {
	        assertEquals(120, Ejercicio17Factorial.factorial(5));
	    }

}


