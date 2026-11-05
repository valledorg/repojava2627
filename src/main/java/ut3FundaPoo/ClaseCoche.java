package ut3FundaPoo;

public class ClaseCoche {


	/* atributos en min y privados*/
	private String sColor; // alt+shift+s -> generate getters and setters
	private int iVelocidad;
	private double dTamanyo;
	
	/*constructor para poder construir los objetos: publico*/
	public ClaseCoche(String paramColorCoche, int paramVelCoche, double paramTamanyo) {
		this.sColor = paramColorCoche;
		this.iVelocidad = paramVelCoche;
		this.dTamanyo = paramTamanyo;
		
	}
	
	public void setColor(String elNuevoColorQueQuieroPoner) { 
	    this.sColor = elNuevoColorQueQuieroPoner; 
	} 

	public String getsColor() { 
	    return sColor; 
	} 

	public void setVelocidad(int laNuevaVelocidad) {
	    this.iVelocidad = laNuevaVelocidad;
	}

	public int getsVelocidad() { 
	    return iVelocidad; 
	} 

	public void setTamanyo(double elNuevoTamanyo) {
	    this.dTamanyo = elNuevoTamanyo;
	}

	public double getsTamanyo() { 
	    return dTamanyo;
	}
	// Alt + Shift + S
	
	@Override
	public String toString() {
		return "ClaseCoche [sColor=" + sColor + ", iVelocidad=" + iVelocidad + ", dTamanyo=" + dTamanyo + "]";
	}
	
	// Métodos propios
	public void acelerar(){
		iVelocidad += 20;
	}
		
	public void pintar() {
		
		sColor = "verde";
	}
	public void tunear(String paramNuevoColor, double dNuevoTamanyo) {
		sColor = paramNuevoColor;
		dTamanyo = dNuevoTamanyo;
	}
}
	
	