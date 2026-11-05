package ut2EstrucControl;

public class Triangulos {
	
	
	public static void izq(int filas) {
		int i,j;
		for(i = 1; i <= filas; i++) {
			for(j = 1; j <= i; j++) {
			System.out.print("*");
		}
		System.out.println("");
	}
}
	
	public static void der(int filas) {
		int i,j,k;
		for(i = 1; i <= filas; i++) {
			
			for(k = 1; k <= filas-i; k++) {
				System.out.print(" ");
			}
			
			for(j = 1; j <= i; j++) {
			System.out.print("*");
		}
		System.out.println("");
	}
}

	public static void main(String[] args) {
		izq(5);
		der(5);

	} // fin main

}
