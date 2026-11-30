package ut4Poo.ComparativaCostes;

public class MotoRepartoGasolina extends Vehiculo {

	private double litrosPor100km;

	public MotoRepartoGasolina(String matricula, double autonomiaKm, boolean enRuta, double litrosPor100km) {
		super(matricula, autonomiaKm, enRuta);

		if (litrosPor100km <= 0) {
			throw new IllegalArgumentException("El consumo en L/100 km debe ser mayor que 0.");
		}
		this.litrosPor100km = litrosPor100km;
	}

	public double getLitrosPor100km() {
		return litrosPor100km;
	}

	public void setLitrosPor100km(double litrosPor100km) {
		if (litrosPor100km <= 0) {
			throw new IllegalArgumentException("El consumo en L/100 km debe ser mayor que 0.");
		}
		this.litrosPor100km = litrosPor100km;
	}

	public double calcularCosteRuta(double km, double precioUnidad) {
		validarRuta(km, precioUnidad);
		return (km / 100.0) * litrosPor100km * precioUnidad;
	}

	@Override
	public String toString() {
		return "MotoRepartoGasolina [litrosPor100km=" + litrosPor100km + ", getMatricula()=" + getMatricula()
				+ ", getAutonomiaKm()=" + getAutonomiaKm() + ", isEnRuta()=" + isEnRuta() + "]";
	}

}