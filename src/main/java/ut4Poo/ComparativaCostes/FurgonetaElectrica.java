package ut4Poo.ComparativaCostes;

public class FurgonetaElectrica extends Vehiculo {

	private double kwhPor100Km;

	public FurgonetaElectrica(String matricula, double autonomiaKm, boolean enRuta, double kwhPor100Km) {
		super(matricula, autonomiaKm, enRuta);

		if (kwhPor100Km <= 0) {
			throw new IllegalArgumentException("El consumo en kWh/100 km debe ser mayor que 0.");
		}
		this.kwhPor100Km = kwhPor100Km;
	}

	public double getKwhPor100Km() {
		return kwhPor100Km;
	}

	public void setKwhPor100Km(double kwhPor100Km) {
		if (kwhPor100Km <= 0) {
			throw new IllegalArgumentException("El consumo en kWh/100 km debe ser mayor que 0.");
		}
		this.kwhPor100Km = kwhPor100Km;
	}

	public double calcularCosteRuta(double km, double precioUnidad) {
		validarRuta(km, precioUnidad);
		return (km / 100.0) * kwhPor100Km * precioUnidad;
	}
	
	@Override
	public String toString() {
		return "FurgonetaElectrica{" + "matricula='" + getMatricula() + '\'' + ", autonomiaKm=" + getAutonomiaKm()
				+ ", enRuta=" + isEnRuta() + ", kwhPor100Km=" + kwhPor100Km + '}';
	}

}