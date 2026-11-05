package ut2EstrucControl;

import java.util.Scanner;

public class PenaSoriana {

	
	/*
	 * Debido a la crisis, Felipe, el dueño del bar de la peña soriana ha notado un descenso de las consumiciones. 
	 * Como no termina de creerse todo lo que dicen en la televisión, ha decidido hacer un estudio de mercado semanal de su establecimiento. 
	 * Para ello, ha estado apuntando la caja diaria que se ha realizado en las últimas semanas. 
	 * Le gustaría saber qué día de la semana se producen el mayor y el menor número de ventas, y si las ventas del domingo superan a la media semanal. 
	 * De esta manera podrá establecer estrategias de marketing que le permitan recuperar algo de las ganancias perdidas.
		El bar la peña soriana abre todos los días menos los Lunes, que utiliza para descansar.
		Realiza un programa que ayude al bar en su cometido. Dada una lista de valores correspondiente a una semana, 
		nuestro programa deberá decirle a Felipe el día de la semana que más y menos ha vendido, y si las ventas del domingo superan la media.
		El programa recibirá la recaudación de cada día de la semana. Será necesario utilizar el bucle for.
		El programa debe mostrar:
		-El día que más se vende
		-El día que menos se vende
		-Después se indicará un SI si el domingo se realizaron más ventas que la media semanal, y NO en caso contrario.
	 */
	
	  private static String diaSemana(int i) {
	        return switch (i) {
	            case 0 -> "Martes";
	            case 1 -> "Miércoles";
	            case 2 -> "Jueves";
	            case 3 -> "Viernes";
	            case 4 -> "Sábado";
	            case 5 -> "Domingo";
	            default -> "Día desconocido";
	        };
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int mayor = Integer.MIN_VALUE;
	        int menor = Integer.MAX_VALUE;
	        int diaMayor = 0;
	        int diaMenor = 0;
	        int suma = 0;
	        int domingo = 0;

	        System.out.println("Introduce la recaudación de martes a domingo");

	        for (int i = 0; i < 6; i++) {
	            System.out.print("Recaudación del " + diaSemana(i) + ":");
	            int recaudacion = sc.nextInt();

	            suma += recaudacion;

	            if (recaudacion > mayor) {
	                mayor = recaudacion;
	                diaMayor = i;
	            }
	            if (recaudacion < menor) {
	                menor = recaudacion;
	                diaMenor = i;
	            }
	            if (i == 5) {
	                domingo = recaudacion;
	            }
	        }

	        double media = suma / 6.0;

	        System.out.println("Mejor día:" + diaSemana(diaMayor));
	        System.out.println("Peor día:" + diaSemana(diaMenor));
	        System.out.println(domingo > media ? "SI" : "NO");

	        sc.close();
	    }

}
