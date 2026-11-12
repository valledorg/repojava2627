package ut2EstrucControl;

public class Ejercicio09For {

	public static void main(String[] args) {
		// for sencillo del 1 al 10
		
		System.out.print("Cuenta ascendente: ");
		for (int i = 1; i <= 10; i++) {
			System.out.print(i + " ");
		}

		
		System.out.print("Cuenta descendente: ");
		for (int i = 10; i > 0; i--) {
			System.out.print(i + " ");
	    }
		
		System.out.print("Números impares: ");
		for (int i = 1; i < 20; i+= 2) {
			System.out.print(i + " ");
		}
		
		
		// con un for la suma de los primeros 100 numeros
		
		int suma = 0;
		for (int i = 1; i <= 100; i++) {
			suma += i;
			
		}
		System.out.println("Suma de los primeros 100 numeros: " + suma);
	
		
		
		// siguiente nivel
		
		System.out.println("Matriz 3x3");
		for (int i = 1; i <= 3; i++) {
			for (int j = 1; j <= 3; j++) {	
			System.out.print("("+i+", "+j+")");
			}
			
			System.out.println();
			
		}
			
		System.out.println("Vamos a pintar un triangulo alineado a la derecha");
		pintarTriangulo();

		// otro ejemplo de for
		for (int i = 0, j = 0; i < 5 && j < 5; i++, j++) {
		    System.out.println(i + " " + j + " ");
		}

		int i = 5;
		int j = ++i;
		int k = i++;
		System.out.println("i=" + i);
		System.out.println("j=" + j);
		System.out.println("k=" + k);

		}

		private static void pintarTriangulo() {
		    System.out.println("Matriz 5x5");
		    for (int i = 1; i <= 5; i++) {
		        for (int j = 1; j <= 5; j++) {
		            if (i + j >= 6) {
		                System.out.print(" *");
		            } else {
		                System.out.print("  ");
		            }
		        }
		        System.out.println();
		    }
		} // fin pintarTriangulo()
	
	
}
