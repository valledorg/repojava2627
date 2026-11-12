package ut2EstrucControl;

public class Ejercicio13Cadenas {

	public static void main(String[] args) {
		// Ejemplos con cadenas
		String str1 = "name";
		String str2 = "name";
		String str3 = new String("name");
		String str4 = "Name";
		System.out.println(str1.equals(str2) ); // true
		System.out.println(str1 == str2); // true
		System.out.println(str1.equals(str3) ); // true
		System.out.println(str1 == str3); // false
		System.out.println(str1.equals(str4) ); // false
		System.out.println(str1 == str4); // false
		System.out.println(str1.equalsIgnoreCase(str4) ); // true

	}

}
