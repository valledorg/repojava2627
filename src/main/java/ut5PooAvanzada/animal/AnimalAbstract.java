package ut5PooAvanzada.animal;

public abstract class AnimalAbstract {
	// Metodo abstracto
	public abstract void hacerSonido();

	// Metodo no abstracto
	public void moverse() {
		System.out.println("El animal se esta moviendo");
	}

}
