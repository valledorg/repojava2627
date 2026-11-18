package ut3FundaPoo.rfef;

public class Centrocampista {

	private String nombre;
	private int edad;
	private int numAsistencias;

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public int getNumAsistencias() {
		return numAsistencias;
	}

	public void setNumAsistencias(int numAsistencias) {
		this.numAsistencias = numAsistencias;
	}

	@Override
	public String toString() {
		return "Centrocampista [nombre=" + nombre + ", edad=" + edad + ", numAsistencias=" + numAsistencias + "]";
	}

	public Centrocampista(String nombre, int edad, int numAsistencias) {
		super();
		this.nombre = nombre;
		this.edad = edad;
		this.numAsistencias = numAsistencias;
	}
	
	

}
