package ut5PooAvanzada.interfazanimal;

public class TestInterfaz {

	public static void main(String[] args) {
		Perro miPerro = new Perro();
		System.out.println("Mi perro dice: " + miPerro.getSound());

		Ballena miBallena = new Ballena();
		System.out.println("Mi ballena dice: " + miBallena.getSound());
		
		
		Animal otroPerro = new Perro();
		System.out.println("Mi otroPerro dice: " + otroPerro.getSound());

	}

}
