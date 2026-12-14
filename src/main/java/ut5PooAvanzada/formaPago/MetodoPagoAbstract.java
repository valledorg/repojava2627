package ut5PooAvanzada.formaPago;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class MetodoPagoAbstract {

	protected String referenciaTransaccion;
	protected LocalDateTime fechaTransaccion;

	public MetodoPagoAbstract(String referenciaTransaccion) {
		super();
		this.referenciaTransaccion = referenciaTransaccion;
		this.fechaTransaccion = LocalDateTime.now();
	}

	public abstract boolean procesarPago(double cantidad);

	public abstract boolean reembolsarPago(double cantidad);

	public String generarRecibo() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		return "--- Recibo de Pago ---" + "\nReferencia: " + referenciaTransaccion + "\nFecha: "
				+ fechaTransaccion.format(formatter);
	}

	public String getReferenciaTransaccion() {
		return referenciaTransaccion;
	}

	public LocalDateTime getFechaTransaccion() {
		return fechaTransaccion;
	}

}
