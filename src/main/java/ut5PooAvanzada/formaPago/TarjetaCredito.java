package ut5PooAvanzada.formaPago;

import java.time.LocalDateTime;

public class TarjetaCredito extends MetodoPagoAbstract {

	private String numeroTarjeta;
	private String titular;
	private String cvv;
	private String fechaVencimiento;

	public TarjetaCredito(String referenciaTransaccion, String numeroTarjeta, String titular, String cvv,
			String fechaVencimiento) {
		super(referenciaTransaccion);
		this.numeroTarjeta = numeroTarjeta;
		this.titular = titular;
		this.cvv = cvv;
		this.fechaVencimiento = fechaVencimiento;
	}

	public String getNumeroTarjeta() {
		return numeroTarjeta;
	}

	public void setNumeroTarjeta(String numeroTarjeta) {
		this.numeroTarjeta = numeroTarjeta;
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public String getCvv() {
		return cvv;
	}

	public void setCvv(String cvv) {
		this.cvv = cvv;
	}

	public String getFechaVencimiento() {
		return fechaVencimiento;
	}

	public void setFechaVencimiento(String fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}
	
	
	@Override
	public boolean procesarPago(double cantidad) {
		return true;
	}
	
	@Override
	public boolean reembolsarPago(double cantidad) {
		return true;
	}
	
	@Override
	public String generarRecibo() {
		return "";
	}

}
