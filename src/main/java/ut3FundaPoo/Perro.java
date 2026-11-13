package ut3FundaPoo;

public class Perro {
	
	private String sNombre;
	private int iEdad;
	private String sRaza;
 
	
	
	// constructor
	
	public Perro(String sNombre, int iEdad, String sRaza) {
		super();
		this.sNombre = sNombre;
		this.iEdad = iEdad;
		this.sRaza = sRaza;
	}
 
	// metodo hacer ruido
	
	public void hacerRuido() {
		System.out.println(sNombre + " dice: Guau guau!");
	}
 
	
	// getters and setters
	
	public String getsNombre() {
		return sNombre;
	}
	public void setsNombre(String sNombre) {
		this.sNombre = sNombre;
	}
	public int getiEdad() {
		return iEdad;
	}
	public void setiEdad(int iEdad) {
		this.iEdad = iEdad;
	}
	public String getsRaza() {
		return sRaza;
	}
	public void setsRaza(String sRaza) {
		this.sRaza = sRaza;
	}
 
	
	// to string
	
	@Override
	public String toString() {
		return "Perro [sNombre=" + sNombre + ", iEdad=" + iEdad + ", sRaza=" + sRaza + "]";
	}
}
