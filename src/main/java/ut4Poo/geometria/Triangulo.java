package ut4Poo.geometria;

public class Triangulo extends Figura {

	private double dBase;
	private double dAltura;

	// Constructor con visibilidad default (~)
	Triangulo(double paramBase, double paramAltura) {
		super();
		this.dBase = paramBase;
		this.dAltura = paramAltura;
	}

	public void calcularArea() {
		this.total = (this.dBase * this.dAltura) / 2;
	}
}