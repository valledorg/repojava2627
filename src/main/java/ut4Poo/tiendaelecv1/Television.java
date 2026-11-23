package ut4Poo.tiendaelecv1;

public class Television extends Electrodomestico {

	// Constantes

	private static final int RESOLUCION_BASE = 30;
	// Atributos

	private int iResolucion;

	// Constructores

	public Television() {
		this(RESOLUCION_BASE);
	}

	// Constructor extra (solo resolución, resto por defecto)

	public Television(int iResolucion) {
		super(MARCA_BASE, MODELO_BASE, PRECIO_ELECTRO_BASE, COLOR_BASE, POTENCIA_BASE, HORAS_BASE, DIAS_BASE, PRECIO_ENERGIA_BASE);
		this.iResolucion = iResolucion;
	}

	// Constructor pedido en el enunciado (resolución + todos los atributos
	// heredados)

	public Television(Marca sMarca, String sModel, double dPrecioElectrodom, String sColor, double dPotencia,
			int iHoras, int iDias, double dPrecioEnergia, int iResolucion) {
		super(sMarca, sModel, dPrecioElectrodom, sColor, dPotencia, iHoras, iDias, dPrecioEnergia);
		this.iResolucion = iResolucion;
	}

	/*
	 * Si el televisior tiene una resolucion mayor de 50 pulgadas aplicar tasa
	 * adicional de 30€ al consumo
	 */

	public double consumoAnual() {
		double dConsumo = super.consumoAnual();
		if (this.iResolucion > 50) {
			dConsumo = (iResolucion > 50) ? dConsumo += 30 : dConsumo;
		}
		return dConsumo;
	}
	
	
}
