package ut1IntroProg.refuerzo;

import java.util.Scanner;

public class ActividadLluvia {
	
	
	/* Diseñar un algoritmo que nos indique si podemos salir a la calle. 
	 * Existen aspectos que influirán en esta decisión: 
	 * si está lloviendo y si hemos terminado nuestras tareas. 
	 * Solo podremos salir a la calle si no está lloviendo y hemos finalizado nuestras tareas. 
	 * Existe una opción en la que, indistintamente de lo anterior, 
	 * podremos salir a la calle: el hecho de que tengamos que ir a 
	 * la biblioteca (para realizar algún trabajo, entregar un libro, etc.). 
	 * Solicitar al usuario (mediante un booleano) si llueve, si ha 
	 * finalizado las tareas y si necesita ir a la biblioteca. 
	 * El algoritmo debe mostrar mediante un booleano (true o false) 
	 * si es posible que se le otorgue permiso para ir a la calle.
	 * */

	public static void main(String[] args) {
		
		boolean llueve, finalizadoTareas, irBiblioteca;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("¿Está lloviendo? (true/false)");
		llueve = sc.nextBoolean();
		
		System.out.println("¿Has finalizados tus tareas? (true/false)");
		finalizadoTareas = sc.nextBoolean();
		
		System.out.println("¿Tienes que salir a la biblioteca? (true/false)");
		irBiblioteca = sc.nextBoolean();
		
		boolean salir = !llueve && finalizadoTareas || irBiblioteca;
		System.out.println("Puedes salir: " + salir);
		
		sc.close();
	}
}