package ut5PooAvanzada.formaPago;

public class TransferenciaBancaria extends MetodoPagoAbstract {

	private String numeroCuentaOrigen;
	private String numeroCuentaDestino;
	private String bancoDestino;

	public TransferenciaBancaria(String referenciaTransaccion, String numeroCuentaOrigen, String numeroCuentaDestino,
			String bancoDestino) {
		super(referenciaTransaccion);
		this.numeroCuentaOrigen = numeroCuentaOrigen;
		this.numeroCuentaDestino = numeroCuentaDestino;
		this.bancoDestino = bancoDestino;
	}

	public String getNumeroCuentaOrigen() {
		return numeroCuentaOrigen;
	}

	public void setNumeroCuentaOrigen(String numeroCuentaOrigen) {
		this.numeroCuentaOrigen = numeroCuentaOrigen;
	}

	public String getNumeroCuentaDestino() {
		return numeroCuentaDestino;
	}

	public void setNumeroCuentaDestino(String numeroCuentaDestino) {
		this.numeroCuentaDestino = numeroCuentaDestino;
	}

	public String getBancoDestino() {
		return bancoDestino;
	}

	public void setBancoDestino(String bancoDestino) {
		this.bancoDestino = bancoDestino;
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
