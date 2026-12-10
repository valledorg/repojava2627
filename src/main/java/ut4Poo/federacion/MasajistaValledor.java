package ut4Poo.federacion;

public class MasajistaValledor extends IntegranteSeleccionValledor {

	private String titulacion;
	private int aniosExperiencia;

	public MasajistaValledor(int id, String nombre, String apellidos, int edad, String titulacion,
			int aniosExperiencia) {
		super(id, nombre, apellidos, edad);
		this.titulacion = titulacion;
		this.aniosExperiencia = aniosExperiencia;
	}

	public void darMasaje() {
		System.out.println("El masajista da un masaje");

	}

	@Override
	public void viajar() {
		System.out.println("El masajista viaja");

	}

	@Override
	public void concentrarse() {
		System.out.println("El masajista se concentra");

	}

	@Override
	public String toString() {
		return "MasajistaValledor [titulacion=" + titulacion + ", aniosExperiencia=" + aniosExperiencia + ", id=" + id
				+ ", nombre=" + nombre + ", apellidos=" + apellidos + ", edad=" + edad + "]";
	}

}
