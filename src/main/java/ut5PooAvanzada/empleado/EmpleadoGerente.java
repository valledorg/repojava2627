package ut5PooAvanzada.empleado;

public class EmpleadoGerente extends EmpleadoAbstract {
	private double bonoPorObjetivos;

	public EmpleadoGerente(String nombre, String apellido, double salarioBase, double bonoPorObjetivos) {
		super(nombre, apellido, salarioBase);
		this.bonoPorObjetivos = bonoPorObjetivos;
	}

	@Override
	public double calcularSalario() {
		return getSalarioBase() + bonoPorObjetivos;
	}

	public double getBonoPorObjetivos() {
		return bonoPorObjetivos;
	}

	public void setBonoPorObjetivos(double bonoPorObjetivos) {
		this.bonoPorObjetivos = bonoPorObjetivos;
	}

	@Override
	public String toString() {
		return "EmpleadoGerente [nombre=" + getNombre() + ", apellido=" + getApellido() + ", idEmpleado="
				+ getIdEmpleado() + ", salarioBase=" + getSalarioBase() + ", bonoPorObjetivos=" + bonoPorObjetivos
				+ "]";
	}
}