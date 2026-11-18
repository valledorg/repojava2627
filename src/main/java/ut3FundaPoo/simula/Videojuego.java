package ut3FundaPoo.simula;

public class Videojuego {

	private String titulo;
	private String plataforma;
	private double precio;

	private static int totalVideojuegos;

	public Videojuego(String titulo, String plataforma, double precio) {
		this.titulo = titulo;
		this.plataforma = plataforma;
		this.precio = precio;
		totalVideojuegos++; // cada objeto nuevo suma 1 al contador
	}

	public String getTitulo() {
		return titulo;
	}

	public String getPlataforma() {
		return plataforma;
	}

	public double getPrecio() {
		return precio;
	}

	public static int getTotalVideojuegos() {
		return totalVideojuegos;
	}

	@Override
	public String toString() {
		return "Videojuego [titulo=" + titulo + ", plataforma=" + plataforma + ", precio=" + precio + "]";
	}
}
