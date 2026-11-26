package ut4Poo.profesor;

public abstract class Profesor {

	private String dniProfesor;
	private String nombre;
	private String apellidos;
	private int edad;
	protected float nomina;
	private Asignaturas modulo;

	public enum Asignaturas {

		BBDD, MARCAS, PROGRAMACION, ENTORNOS, INTERFACES
	}

	public Profesor(String dniProfesor, String nombre, String apellidos, int edad, Asignaturas modulo) {
		this.dniProfesor = dniProfesor;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.edad = edad;
		this.modulo = modulo;
		this.nomina = 0;
	}

	public float getNomina() {
		return nomina;
	}

	public abstract void importeNomina(float sueldoBase, float complementos);

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Profesor other = (Profesor) obj;
		return Float.floatToIntBits(nomina) == Float.floatToIntBits(other.nomina);
	}

	@Override
	public String toString() {
		return "Profesor [dniProfesor=" + dniProfesor + ", nombre=" + nombre + ", apellidos=" + apellidos
				+ ", edad=" + edad + ", nomina=" + nomina + ", modulo=" + modulo + "]";
	}
}