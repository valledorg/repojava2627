package ut3FundaPoo;

public class Contador {
	// Variable estatica comun a todos los objetos, solo se guarda 1 vez para todos los objetos
	static int contadorLocalStatic = 0; 

	public Contador() {
		// quiero que cada vez que cree un objeto de tipo Contador se incremente la variable
		contadorLocalStatic++;
		System.out.println("En el constructor de Contador y vale = " + contadorLocalStatic);
		
		
	}
	
	
	@Override
	public String toString() {
		return "contadorLocalStatic = " + contadorLocalStatic;
	
	}
}