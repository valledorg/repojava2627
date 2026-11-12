package ut3FundaPoo;

public class PetShop {

	private String sNombre;
	private String sDireccion;
	private Cliente cliente;

	
	// constructor 
	
	public PetShop(String sNombre, String sDireccion) {
		super();
		this.sNombre = sNombre;
		this.sDireccion = sDireccion;
	}

	
	// metodo agregar cliente
	
	public void agregarCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	// getters and setters
	
	public String getsNombre() {
		return sNombre;
	}
	public void setsNombre(String sNombre) {
		this.sNombre = sNombre;
	}
	public String getsDireccion() {
		return sDireccion;
	}
	public void setsDireccion(String sDireccion) {
		this.sDireccion = sDireccion;
	}
	public Cliente getCliente() {
		return cliente;
	}
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	
	// to string
	
	@Override
	public String toString() {
		return "PetShop [sNombre=" + sNombre + ", sDireccion=" + sDireccion + ", cliente=" + cliente + "]";
	}
	

}