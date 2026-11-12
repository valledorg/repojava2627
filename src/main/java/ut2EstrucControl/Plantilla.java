package ut2EstrucControl;
import java.util.Scanner;

public class Plantilla {
    public static void main(String[] args) {
        
    	Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            // Menú
            System.out.println("1. Bucle for (2 al 20)");
            System.out.println("2. Bucle while (21 al 1)");
            System.out.println("3. Salir");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    for (int i = 2; i <= 20; i++) {
                        System.out.println(i);
                    }
                    break;
                case 2:
                    int contador = 21;
                    while (contador >= 1) {
                        System.out.println(contador);
                        contador--;
                    }
                    break;
                case 3:
                    System.out.println("Adiós");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 3);

        sc.close();
    }
}