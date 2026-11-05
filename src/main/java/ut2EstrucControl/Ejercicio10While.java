package ut2EstrucControl;

public class Ejercicio10While {

	public static void main(String[] args) {
		
		// for sencillo del 1 al 10
		
		System.out.println("Cuenta ascendente: ");
		for (int i = 1; i <= 10; i++) {
			System.out.println(i + " ");
		}
		System.out.println("Cuenta ascedente: ");
		int i = 1;
		while(i <= 10) {
			System.out.println(i + " ");
			i++;
		}
		
		
		System.out.println("Cuenta regresiva: ");
		int contador = 10;
		while (contador >= 1) {
			System.out.println(contador + " ");
			contador--;
		}
		
		// pintar los 100 primeros pares
		
		System.out.println("Par hasta 100: ");
		int numero = 2;
		while (numero <= 100) {
		    System.out.println(numero + " ");
		    numero += 2;
		}
		// con porcentaje
		System.out.println("Par hasta 100: ");
		int num = 1;
		while (num <= 100) {
		    if (esPar(num)) {
		        System.out.println(num + " ");
		        num++;
		    }
		    
		}
		
		// con porcentaje sin priv
		System.out.println("Par hasta 100: ");
		int num1 = 1;
		while (num1 <= 100) {
			if (num1 % 2 == 0) {
				System.out.println(num1 + " ");
				num1++;
			}
		}
		
		
		// otro ejemplo de while
		
		System.out.println();
		String sCad = "Hola ";
		contador = 1;
		while (contador <= 5) {
			sCad += contador;
			contador++;
		}
		System.out.println(sCad + " ");
			
		
			
	}// fin main
	
	// funcion que recibe un numero entero y dice si es par o no
	/**
	 * @param iNum
	 * @return boolean
	 */
		
	private static boolean esPar(int iNum ) {
		
		return iNum % 2 == 0;
		
	}
		
}
