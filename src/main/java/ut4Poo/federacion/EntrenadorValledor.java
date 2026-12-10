package ut4Poo.federacion;

public class EntrenadorValledor extends IntegranteSeleccionValledor {

	private String idFederacion;

	public EntrenadorValledor(int id, String nombre, String apellidos, int edad, String idFederacion) {
		super(id, nombre, apellidos, edad);
		this.idFederacion = idFederacion;
	}

	public void dirigirPartido() {
		System.out.println("Los entrenadores dirigen el partido");

	}

	public void dirigirEntrenamiento() {
		System.out.println("Los entrenadores dirigen el entrenamiento");

	}

	@Override
	public void viajar() {
		System.out.println("Los entrenadores viajan");

	}

	@Override
	public void concentrarse() {
		System.out.println("Los entrenadores se concentran");

	}

	@Override
	public String toString() {
		return "EntrenadorValledor [idFederacion=" + idFederacion + ", id=" + id + ", nombre=" + nombre + ", apellidos="
				+ apellidos + ", edad=" + edad + "]";
	}

}
