package ut3FundaPoo.simula;

public class TiendaVideojuegos {
	private String nombre;
	private String direccion;
	private Cliente cliente;
	
	public TiendaVideojuegos(String nombre, String direccion) {
		this.nombre = nombre;
		this.direccion = direccion;
	}
	
	public void registrarCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	
	public String getNombre() {
		return nombre;
	}

	public String getDireccion() {
		return direccion;
	}

	public Cliente getCliente() {
		return cliente;
	}

	@Override
	public String toString() {
		return "TiendaVideojuegos [nombre=" + nombre + ", direccion=" + direccion + ", cliente=" + cliente + "]";
	}
}
