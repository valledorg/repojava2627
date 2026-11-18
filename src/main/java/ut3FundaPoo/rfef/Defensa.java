package ut3FundaPoo.rfef;

public class Defensa {

	private String nombre;
	private int edad;
	private int penaltisCometidos;

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public int getPenaltisCometidos() {
		return penaltisCometidos;
	}

	public void setPenaltisCometidos(int penaltisCometidos) {
		this.penaltisCometidos = penaltisCometidos;
	}

	@Override
	public String toString() {
		return "Defensa [nombre=" + nombre + ", edad=" + edad + ", penaltisCometidos=" + penaltisCometidos + "]";
	}

	public Defensa(String nombre, int edad, int penaltisCometidos) {
		super();
		this.nombre = nombre;
		this.edad = edad;
		this.penaltisCometidos = penaltisCometidos;
	}
	
	

}
