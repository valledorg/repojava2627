package ut1IntroProg;
import java.util.Scanner;

public class Ejercicio32 {
	
	public static int calcularEdadActual (int anyoNacimiento , int anyoActual) {
    	return anyoActual - anyoNacimiento;

	}
	
    	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        System.out.print("Qué año es: ");
        int anyoActual = sc.nextInt();

        System.out.print("Qué año naciste: ");
        int anyoNacimiento = sc.nextInt();

        int edadActual = anyoActual - anyoNacimiento;
        System.out.print("Tienes: " + edadActual);

        sc.close();
        
       }
}


