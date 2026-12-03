package ut5PooAvanzada.empleado;

public class EmpleadoVendedor extends EmpleadoAbstract {
	private double comisionPorVenta;
	private double ventasRealizadas;

	public EmpleadoVendedor(String nombre, String apellido, double salarioBase, double comisionPorVenta) {
		super(nombre, apellido, salarioBase);
		this.comisionPorVenta = comisionPorVenta;
		this.ventasRealizadas = 0;
	}

	public void registrarVenta(double importe) {
		ventasRealizadas += importe;
	}

	@Override
	public double calcularSalario() {
		return getSalarioBase() + (comisionPorVenta * ventasRealizadas);
	}

	public double getComisionPorVenta() {
		return comisionPorVenta;
	}

	public void setComisionPorVenta(double comisionPorVenta) {
		this.comisionPorVenta = comisionPorVenta;
	}

	public double getVentasRealizadas() {
		return ventasRealizadas;
	}

	@Override
	public String toString() {
		return "EmpleadoVendedor [nombre=" + getNombre() + ", apellido=" + getApellido() + ", idEmpleado="
				+ getIdEmpleado() + ", salarioBase=" + getSalarioBase() + ", comisionPorVenta=" + comisionPorVenta
				+ ", ventasRealizadas=" + ventasRealizadas + "]";
	}
}