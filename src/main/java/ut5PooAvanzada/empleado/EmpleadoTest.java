package ut5PooAvanzada.empleado;

public class EmpleadoTest {

	public static void main(String[] args) {

		EmpleadoGerente gerente1 = new EmpleadoGerente("Mario", "Valledor", 3000, 500);
		gerente1.getNombre();
		gerente1.getApellido();
		gerente1.calcularSalario();

		EmpleadoVendedor vendedor1 = new EmpleadoVendedor("Diego", "López", 5000, 200);
		vendedor1.getVentasRealizadas();
		vendedor1.getNombre();
		vendedor1.getApellido();
		vendedor1.calcularSalario();
		
		vendedor1.registrarVenta(10000);
		vendedor1.registrarVenta(5000);
	}

}
