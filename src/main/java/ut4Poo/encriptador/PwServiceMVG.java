package ut4Poo.encriptador;

import org.jasypt.util.password.BasicPasswordEncryptor;


public class PwServiceMVG {
	private BasicPasswordEncryptor passwordEncryptor;

	public PwServiceMVG() {
		this.passwordEncryptor = new BasicPasswordEncryptor();
	}
	
	/**
	 * Método que recibe una contraseña y la encripta
	 * @param contrasena
	 * @return contraseña encriptada
	 */
	public String encriptarContrasena(String contrasena) {
		
		return passwordEncryptor.encryptPassword(contrasena);
	}
	
	public boolean verificarContrasena(String contrasenaEnPlano, String pwEncriptada) {
		return passwordEncryptor.checkPassword(contrasenaEnPlano, pwEncriptada);
		
	
	}
	
}
