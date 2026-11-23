package ut4Poo.animales;

public class Animal {
	
	String nombre;
	int edad;
	
	public Animal(String nombre, int edad) {
		this.nombre = nombre;
		this.edad = edad;
	}
	
	public void saludar() {
		if (this instanceof Gato)
			System.out.println("digo, ¡Miau!");
		else if (this instanceof Perro)
			System.out.println("digo ¡Guau!");
	}

}
