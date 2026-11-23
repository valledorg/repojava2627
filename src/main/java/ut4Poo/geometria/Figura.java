package ut4Poo.geometria;

public class Figura {
	
	// Modificador # (protected): accesible por Figura y sus subclases
		protected double total = 0;

		// Constructor por defecto
		public Figura() {
		}

		// Modificador + (public)
		public void mostrarArea() {
			System.out.println("El área calculada es: " + this.total);
		}

		public void calcularArea() {
			// Se deja vacío para que cada subclase implemente su propia fórmula
		}



}//fin
