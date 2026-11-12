package ut3FundaPoo;

public class PersonaTest {

	public static void main(String[] args) {
		// Voy a crear a la persona
		
		Persona personaMario = new Persona("Mario", 18, 1.8);
		
		System.out.println("Como se llama? " + personaMario.getNombre());
		System.out.println("y que edad tiene? " + personaMario.getEdad());
		System.out.println("y estatura? " + personaMario.getEstatura());
		
		personaMario.saludar();
		
		// Ver todos los atributos usando toString
        System.out.println("Atributos iniciales: " + personaMario.toString());

        // Hacer que cumpla años
        personaMario.cumplirAnyos();
        
        // Hacer que crezca
        personaMario.crecer(0.05);

        // atributos actualizados
        System.out.println("Atributos después de crecer y cumplir años: " + personaMario.toString());		


	}

}
