package ut3FundaPoo;

public class CuentaBancaria {
	
	private String sTitular;
	private double dSaldo;
	private static int numeroCuentas = 0;
	
	public CuentaBancaria(String sTitular, double dSaldo) {
		super();
		this.sTitular = sTitular;
		this.dSaldo = dSaldo;
		numeroCuentas++;
	}
	
	// Métodos
	
	public void ingresar(double paramNuevoSaldo) {
		
		if (dSaldo > 0) {
			dSaldo = dSaldo + paramNuevoSaldo;
			
		}
	}
	
	public void retirar (double paramNuevoSaldo) {
		
		if (dSaldo > 0) {
			dSaldo = dSaldo - paramNuevoSaldo;
		}
		
	}
	
	public void consultarSaldo() {
		
		System.out.println("El saldo actual de Mario es: " + dSaldo + " €");
		
		
	}
	
	public void getTitular() {
		
		System.out.println("El titular de la cuenta es " + sTitular);
		
	}
	
	public static void setNumeroCuentas(int numeroCuentas) {
		CuentaBancaria.numeroCuentas = numeroCuentas;
	}
	
	
	
	@Override
	public String toString() {
		return "CuentaBancaria [sTitular=" + sTitular + ", dSaldo=" + dSaldo + "]";
	}

	
	
	public String getsTitular() {
		return sTitular;
	}

	public void setsTitular(String sTitular) {
		this.sTitular = sTitular;
	}

	public double getdSaldo() {
			return dSaldo;
	}

	public void setdSaldo(double dSaldo) {
		this.dSaldo = dSaldo;
	} 
	
	
	
}
