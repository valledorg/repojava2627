package ut2EstrucControl;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio15Num {

	public static void main(String[] args) {
	    
	    Scanner sc = new Scanner(System.in);
	    
	    try {
	        System.out.print("Introduce un número: ");
	        int num1 = sc.nextInt();
	        
	        System.out.print("Introduce otro numero: ");
	        int num2 = sc.nextInt();
	        
	        System.out.println("Resultado division: " + num1/num2);
	      
	        
	        
	    } catch (InputMismatchException ime) {
	        System.err.println("Error al leer el número, debe ser un número entero.");
	        ime.printStackTrace();
	    }
	    catch (ArithmeticException ae) {
	    	System.err.println("Error al leer el numero, debe ser un numero distinto de cero.");
	    	//ae.printStackTrace();
	    }
	    finally {
	    	// Codigo que se ejecuta siempre, falle o no falle
	    	System.out.println("Este codigo siempre se ejecuta. Cerramos Scanner");
	    	sc.close();
	    }
	    
	}	
}


