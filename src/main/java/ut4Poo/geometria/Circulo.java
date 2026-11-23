package ut4Poo.geometria;

public class Circulo extends Figura {

	// En el diagrama aparece como atributo privado (- PI : double)
		private double PI = 3.1416;
		private double radio;

		// Constructor con visibilidad default (~)
		Circulo(double paramRadio) {
			super();
			this.radio = paramRadio;
		}

		public void calcularArea() {
			this.total = this.PI * (this.radio * this.radio);
		}
}

