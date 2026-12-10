package ut4Poo.federacion;

public class JugadorValledor extends IntegranteSeleccionValledor {

	private int dorsal;
	private String demarcacion;

	public JugadorValledor(int id, String nombre, String apellidos, int edad, int dorsal, String demarcacion) {
		super(id, nombre, apellidos, edad);
		this.dorsal = dorsal;
		this.demarcacion = demarcacion;
	}

	public void jugarPartido() {

		System.out.println("Los jugadores juegan un partido");

	}

	public void entrenar() {
		System.out.println("Los jugadores entrenan");

	}

	@Override
	public void viajar() {
		System.out.println("Los jugadores viajan");

	}

	@Override
	public void concentrarse() {
		System.out.println("Los jugadores se concentran");

	}

	@Override
	public String toString() {
		return "JugadorValledor [dorsal=" + dorsal + ", demarcacion=" + demarcacion + ", id=" + id + ", nombre="
				+ nombre + ", apellidos=" + apellidos + ", edad=" + edad + "]";
	}

}
