package ut3FundaPoo;

public class ClaseCocheTest {

	public static void main(String[] args) {
		// Voy a crear el coche de Juan
		
		ClaseCoche cocheJuan = new ClaseCoche("rojo", 80, 12.8);
				
		System.out.println("De que color es el coche? " + cocheJuan.getsColor());
		System.out.println("y a que velocidad va? " + cocheJuan.getsVelocidad());
		System.out.println("y tamaño? " + cocheJuan.getsTamanyo());

		//voy a pintar el coche
		cocheJuan.setColor("negro");
		System.out.println("De que color es el coche ahora? " + cocheJuan.getsColor());
		
		//Voy a ver todos los atributos
		System.out.println("Ver todos los atributos del coche de una " + cocheJuan.toString());
		cocheJuan.acelerar();
		System.out.println(cocheJuan.toString());
		cocheJuan.pintar();
		System.out.println(cocheJuan.toString());
		cocheJuan.tunear("azul", 23.8);
		System.out.println(cocheJuan.toString());
		}
	}

