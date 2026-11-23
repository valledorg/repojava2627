package ut4Poo.animalabstract;

abstract class Animal {

	// Metodo abstracto

	public abstract void hacerSonido();

	// Metodo concreto

	public void moverse() {
		System.out.println("El animal se esta moviendo");
	}

} // fin de la clase animal

//Defino ahora una clase Perro

class Perro extends Animal {

	@Override
	public void hacerSonido() {
		System.out.println("¡GUAU GUAU!");

	}

}

class Vaca extends Animal {

	@Override
	public void hacerSonido() {
		System.out.println("¡MUUUU!");
		
	}
	
}
