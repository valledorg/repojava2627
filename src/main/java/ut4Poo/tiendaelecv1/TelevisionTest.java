package ut4Poo.tiendaelecv1;

public class TelevisionTest {
	
    public static void main(String[] args) {

	
	Television miTele1 = new Television(Marca.LG, "LH89", 600, "gris", 220, 4, 7, 0.40397, 65);
	
    Television miTele2 = new Television(Marca.Samsung, "QE65", 600, "negro", 220, 4, 7, 0.40738, 65);

    
    System.out.println("Para esta televisión: " + miTele1);
    System.out.println("El consumo es: " + miTele1.consumoAnual());

    System.out.println("Para esta televisión: " + miTele2);
    System.out.println("El consumo es: " + miTele2.consumoAnual());

    // Comprobamos si consumen lo mismo
    System.out.println("Consumen lo mismo: " + miTele1.equals(miTele2));

    }
}