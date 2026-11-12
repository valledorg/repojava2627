package ut3FundaPoo;

public class Cliente {
	
	private String sNombre;
	private String sDireccion;
	private Perro perro;
 
	
	// constructor
	
	public Cliente(String sNombre, String sDireccion) {
		super();
		this.sNombre = sNombre;
		this.sDireccion = sDireccion;
	}
 
	// metodo comprar perro 
	
	public void comprarPerro(Perro perro) {
		this.perro = perro;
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
	public Perro getPerro() {
		return perro;
	}
	public void setPerro(Perro perro) {
		this.perro = perro;
	}
 
	
	// to string
	
	@Override
	public String toString() {
		return "Cliente [sNombre=" + sNombre + ", sDireccion=" + sDireccion + ", perro=" + perro + "]";
	}
	
}
