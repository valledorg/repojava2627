package ut5PooAvanzada.interfazmult;

public class GatoTest {

	public static void main(String[] args) {

		System.out.println("Gato 1");
		NoiseMaker miRuido = new Gato();
		System.out.println("" + miRuido.makeNoise());
	}

}
