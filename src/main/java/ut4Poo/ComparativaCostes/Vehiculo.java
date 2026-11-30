package ut4Poo.ComparativaCostes;

abstract class Vehiculo {

	private String matricula;
	private double autonomiaKm;
	private boolean enRuta;

	public Vehiculo(String matricula, double autonomiaKm, boolean enRuta) {

		// matricula: no nula ni vacía (IllegalArgumentException si no cumple).

		if (matricula == null || matricula.isEmpty()) {
			throw new IllegalArgumentException("La matrícula no puede ser nula ni estar vacía.");
		}

		// autonomiaKm: mayor que 0 (IllegalArgumentException si es menor o igual que
		// 0).

		if (autonomiaKm <= 0) {
			throw new IllegalArgumentException("Debe ser mayor que 0");
		}

		this.matricula = matricula;
		this.autonomiaKm = autonomiaKm;
		this.enRuta = enRuta;
	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		if (matricula == null || matricula.isEmpty()) {
			throw new IllegalArgumentException("La matrícula no puede ser nula ni estar vacía.");
		}
		this.matricula = matricula;
	}

	public double getAutonomiaKm() {
		return autonomiaKm;
	}

	public void setAutonomiaKm(double autonomiaKm) {
		if (autonomiaKm <= 0) {
			throw new IllegalArgumentException("Debe ser mayor que 0");
		}
		this.autonomiaKm = autonomiaKm;
	}

	public boolean isEnRuta() {
		return enRuta;
	}

	public void setEnRuta(boolean enRuta) {
		this.enRuta = enRuta;
	}

	public abstract double calcularCosteRuta(double km, double precioUnidad);

	public void validarRuta(double km, double precioUnidad) {
		if (km <= 0 || precioUnidad <= 0) {
			throw new IllegalArgumentException("Debe ser mayor que 0");
		}
	}

}