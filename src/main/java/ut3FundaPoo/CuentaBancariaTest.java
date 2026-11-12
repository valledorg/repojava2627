package ut3FundaPoo;

public class CuentaBancariaTest {

	public static void main(String[] args) {
		
		CuentaBancaria cuentaMario = new CuentaBancaria("Mario", 1000);
		
		cuentaMario.getTitular();

		cuentaMario.consultarSaldo();
				
		cuentaMario.ingresar(500);
		cuentaMario.consultarSaldo();

		cuentaMario.retirar(200);
		
		cuentaMario.consultarSaldo();
		
	}

}
