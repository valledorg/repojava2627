package ut1IntroProg;

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/* Esto tambien es un comentario */
		
		System.out.println(8);
		System.out.println(351);
		System.out.print(56);
		System.out.println(78);
		System.out.println("Texto");
		
		/*Las variables permiten almacenar información
		 * y siempre (en java) hay que indicar el tipo, es decir si es una cadena, si es número, si es fecha, etc
		 * ¿qué tipos hay?
		 * - String - texto como "hola"
		 * - int - números enteros sin decimales
		 * - float - números con decimales
		 * - char - caracteres individuales como 'a', 'b' van entre comillas simples
		 * - boolean - alamcena valores boleanos/binarios True/False
		 */
		
		String nombre = "Ada Lovelace";
		System.out.println("La primera pogramadora: "+nombre);
		
		int unNum = 20;
		System.out.println(unNum);
		//Puedo declarar la variable sin asignar un valor y asignarlo despues
		int otroNum;
		otroNum=25;
		System.out.println(otroNum);
		
		otroNum=7;
		System.out.println(otroNum);
		
		int x = 5;
		int y = 6;
		int z = 60;
		System.out.println(x+y+z);
		//y esto?
		System.out.println("x+y+z");
		
		x=y=z=72;
		System.out.println(x+y+x);
		
		//Las variables SIEMPRE en minuscula
		//las CONSTANTES siempre en MAYUSCULA
		
		//final double PI = 3.1416
		final int MAYORIA_EDAD = 18;
		System.out.println(MAYORIA_EDAD);

		

	}

}
