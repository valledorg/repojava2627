package ut4Poo.encriptador;

import org.jasypt.util.password.PasswordEncryptor;

public class PwServiceMVGTest {

	public static void main(String[] args) {
		// mi clase para encriptar contraseñas
		PwServiceMVG servicioEncriptador = new PwServiceMVG();
		String passwordDeMario = "osopanda32";

		String passwordEncriptada = servicioEncriptador.encriptarContrasena(passwordDeMario);
		System.out.println("La passwordEncriptada es: " + passwordEncriptada);
		// vtK/IjjQZok+cZfZ8aRQhEeIKZeRTSDx
		
		// Vamos a comprobarlo
		boolean esValida = servicioEncriptador.verificarContrasena(passwordDeMario, passwordEncriptada);
		System.out.println("¿Es una password válida? " + esValida);
	}
}
