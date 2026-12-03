package ut5PooAvanzada.animal;

public class AnimalTest {

	public static void main(String[] args) {

		AnimalPerro perro1 = new AnimalPerro();
		perro1.hacerSonido();
		perro1.buscarPelota();

		AnimalGato gato1 = new AnimalGato();
		gato1.hacerSonido();
		gato1.arañar();

	}

}
