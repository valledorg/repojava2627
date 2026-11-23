package ut4Poo.geometria;

public class Rectangulo extends Figura {

	// Modificador - (private): encapsulamiento
	private double base;
	private double altura;

	// Modificador ~ (default / package-private): sin palabra clave delante
	Rectangulo(double paramBase, double paramAltura) {
		super();
		this.base = paramBase;
		this.altura = paramAltura;
	}

	// Redefinición del método heredado de Figura
	public void calcularArea() {
		this.total = this.base * this.altura;
	}
	
	
	
	

}// fin
