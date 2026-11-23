package ut3FundaPoo.exaut3;

public class Curso {

	private String nombre;
	private int horas;
	private double precio;

	private static int totalCursos;

	public Curso(String nombre, int horas, double precio) {
		super();
		this.nombre = nombre;
		this.horas = horas;
		this.precio = precio;
		totalCursos++;
	}

	public static int getTotalCursos() {
		return totalCursos;
	}

	public String getNombre() {
		return nombre;
	}

	public int getHoras() {
		return horas;
	}

	public double getPrecio() {
		return precio;
	}

	@Override
	public String toString() {
		return "Curso [nombre=" + nombre + ", horas=" + horas + ", precio=" + precio + "]";
	}

	
}
